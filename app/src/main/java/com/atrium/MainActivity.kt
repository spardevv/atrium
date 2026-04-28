package com.atrium

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.atrium.data.util.ImageStorageManager
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.atrium.data.local.AppDatabase
import com.atrium.data.remote.AuthRemoteDataSource
import com.atrium.data.remote.MockAuthRemoteDataSource
import com.atrium.data.remote.RealAuthRemoteDataSource
import com.atrium.data.repository.AuthRepositoryImpl
import com.atrium.data.repository.SettingsRepositoryImpl
import com.atrium.domain.usecase.LoginUseCase
import com.atrium.ui.dev.DevOptionsScreen
import com.atrium.ui.greetings.GreetingsScreen
import com.atrium.ui.login.LoginScreen
import com.atrium.ui.login.LoginViewModel
import com.atrium.ui.permissions.PermissionsScreen
import com.atrium.ui.theme.AtriumTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initialize mock images
        ImageStorageManager(this).initMockImages()
        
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
                        AtriumApp(userName = loggedUser?.username ?: "Usuário")
                    }
                }
            }
        }
    }
}

enum class AppState {
    GREETINGS, PERMISSIONS, LOGIN
}

@PreviewScreenSizes
@Composable
fun AtriumApp(userName: String = "Android") {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label,
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it },
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            GreetingsScreen(
                name = userName,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    HOME("Home", R.drawable.ic_home),
    FAVORITES("Favorites", R.drawable.ic_favorite),
    PROFILE("Profile", R.drawable.ic_account_box),
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AtriumTheme {
        GreetingsScreen("Android")
    }
}
