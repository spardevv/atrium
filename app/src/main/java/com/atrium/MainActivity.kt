package com.atrium

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.atrium.data.local.AppDatabase
import com.atrium.data.remote.AuthRemoteDataSource
import com.atrium.data.remote.MockAuthRemoteDataSource
import com.atrium.data.remote.MockEnterpriseRemoteDataSource
import com.atrium.data.remote.RealAuthRemoteDataSource
import com.atrium.data.repository.AuthRepositoryImpl
import com.atrium.data.repository.EnterpriseRepositoryImpl
import com.atrium.data.repository.SettingsRepositoryImpl
import com.atrium.data.util.ImageStorageManager
import com.atrium.domain.model.Cashier
import com.atrium.domain.model.Category
import com.atrium.domain.model.Product
import com.atrium.domain.usecase.LoginUseCase
import com.atrium.ui.dev.DevOptionsScreen
import com.atrium.ui.greetings.GreetingsScreen
import com.atrium.ui.login.LoginScreen
import com.atrium.ui.login.LoginViewModel
import com.atrium.ui.permissions.PermissionsScreen
import com.atrium.ui.products.ProductsScreen
import com.atrium.ui.theme.AtriumTheme
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initialize mock images
        val imageStorageManager = ImageStorageManager(this)
        imageStorageManager.initMockImages()
        
        // Simples injeção manual para o exemplo
        val db = AppDatabase.getDatabase(this)
        val settingsRepository = SettingsRepositoryImpl(this)
        
        // Em um projeto real, isso seria decidido pelo Hilt com base no flavor
        val remoteDataSource: AuthRemoteDataSource = if (BuildConfig.FLAVOR == "dev") {
            MockAuthRemoteDataSource(this)
        } else {
            RealAuthRemoteDataSource()
        }
        
        val authRepository = AuthRepositoryImpl(remoteDataSource, db.userDao())
        val loginUseCase = LoginUseCase(authRepository)
        val loginViewModel = LoginViewModel(loginUseCase)

        val enterpriseRemoteDataSource = if (BuildConfig.FLAVOR == "dev") {
            MockEnterpriseRemoteDataSource(this)
        } else {
            MockEnterpriseRemoteDataSource(this) 
        }
        val enterpriseRepository = EnterpriseRepositoryImpl(
            enterpriseRemoteDataSource,
            db.categoryDao(),
            db.productDao(),
            db.cashierDao(),
            imageStorageManager
        )

        setContent {
            AtriumTheme {
                val loggedUser by authRepository.getLoggedUser().collectAsState(initial = null)
                
                var hasPromptedDevOptions by rememberSaveable { 
                    mutableStateOf(BuildConfig.FLAVOR != "dev") 
                }

                var appState by rememberSaveable { 
                    mutableStateOf(if (settingsRepository.isFirstRun()) AppState.GREETINGS else AppState.LOGIN) 
                }

                when {
                    !hasPromptedDevOptions -> {
                        DevOptionsScreen { autoFill ->
                            hasPromptedDevOptions = true
                            if (autoFill) {
                                lifecycleScope.launch {
                                    authRepository.login("admin", "123456")
                                }
                            }
                        }
                    }
                    ((loggedUser == null) && (appState == AppState.GREETINGS)) -> {
                        Box(modifier = Modifier.fillMaxSize()) {
                            GreetingsScreen(name = "Novo Usuário")
                            Button(
                                onClick = { appState = AppState.PERMISSIONS },
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(bottom = 64.dp),
                            ) {
                                Text("Próximo")
                            }
                        }
                    }
                    ((loggedUser == null) && (appState == AppState.PERMISSIONS)) -> {
                        PermissionsScreen {
                            settingsRepository.setFirstRunCompleted()
                            appState = AppState.LOGIN
                        }
                    }
                    ((loggedUser == null) && (appState == AppState.LOGIN)) -> {
                        LoginScreen(
                            viewModel = loginViewModel,
                        ) {
                            // O estado mudará automaticamente via loggedUser
                        }
                    }
                    loggedUser != null -> {
                        LaunchedEffect(Unit) {
                            enterpriseRepository.syncData(1)
                        }

                        val categories by enterpriseRepository.getCategories(1).collectAsState(initial = emptyList())
                        val products by enterpriseRepository.getProducts(1).collectAsState(initial = emptyList())
                        val openCashier by enterpriseRepository.getOpenCashier().collectAsState(initial = null)

                        AtriumApp(
                            userName = loggedUser?.username ?: "Usuário",
                            categories = categories,
                            products = products,
                            openCashier = openCashier
                        )
                    }
                }
            }
        }
    }
}

enum class AppState {
    GREETINGS, PERMISSIONS, LOGIN
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AtriumApp(
    userName: String = "Android",
    categories: List<Category> = emptyList(),
    products: List<Product> = emptyList(),
    openCashier: Cashier? = null
) {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.PRODUCTS) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = "Atrium",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Olá, $userName",
                        style = MaterialTheme.typography.titleMedium
                    )
                    
                    HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
                    
                    // Cashier Info
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            if (openCashier != null) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.LockOpen,
                                        contentDescription = null,
                                        tint = Color(0xFF4CAF50),
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Caixa Aberto",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = Color(0xFF4CAF50),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = openCashier.name,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Atendente: ${openCashier.attendant}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                val openedAt = openCashier.openedAt?.let {
                                    try {
                                        val date = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault()).parse(it)
                                        SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(date!!)
                                    } catch (e: Exception) {
                                        "---"
                                    }
                                } ?: "---"
                                
                                Text(
                                    text = "Desde: $openedAt",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontStyle = FontStyle.Italic
                                )
                            } else {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Lock,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Caixa Fechado",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.error,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    AppDestinations.entries.forEach { destination ->
                        NavigationDrawerItem(
                            label = { Text(destination.label) },
                            selected = currentDestination == destination,
                            onClick = {
                                currentDestination = destination
                                scope.launch { drawerState.close() }
                            },
                            icon = { Icon(imageVector = destination.icon, contentDescription = null) },
                            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                        )
                    }
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text(currentDestination.label) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )
            },
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                when (currentDestination) {
                    AppDestinations.PRODUCTS -> {
                        ProductsScreen(categories = categories, products = products)
                    }
                    else -> {
                        GreetingsScreen(name = userName)
                    }
                }
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
) {
    PRODUCTS("Produtos", Icons.Default.ShoppingCart),
    HOME("Início", Icons.Default.Home),
    FAVORITES("Favoritos", Icons.Default.Favorite),
    PROFILE("Perfil", Icons.Default.Person),
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AtriumTheme {
        GreetingsScreen("Android")
    }
}
