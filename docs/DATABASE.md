# Documentação de Banco de Dados

Este documento descreve a estrutura de dados e diagramas do projeto Atrium.

## Esquema do Banco de Dados (DBML)

```dbml
Table enterprise {
  id integer [primary key]
  name varchar [not null]
  logo text
  created_at datetime [default: `now()`]
}

Table users {
  id integer [primary key]
  username varchar [unique, not null]
  role varchar [not null] // admin, cashier, manager
  password varchar [not null]
  enterprise_id integer [not null]
  created_at datetime [default: `now()`]
}

Table local {
  id integer [primary key]
  name varchar [not null]
  active bool [default: true]
  initial_time datetime
  end_time datetime
  enterprise_id integer [not null]
  created_at datetime [default: `now()`]
}

Table cashier {
  id integer [primary key]
  name varchar
  open bool [default: false]
  local_id integer [not null]
  attendant varchar
  opened_at datetime
  closed_at datetime
}

Table category {
  id integer [primary key]
  name varchar [not null]
  image text
  local_id integer [not null]
}

Table products {
  id integer [primary key]
  name varchar [not null]
  image text
  price decimal(10,2) [not null]
  category_id integer [not null]
  local_id integer [not null]
  active bool [default: true]
  created_at datetime [default: `now()`]
} 

Ref: users.enterprise_id > enterprise.id

Ref: local.enterprise_id > enterprise.id

Ref: cashier.local_id > local.id
Ref: cashier.user_id > users.id

Ref: category.local_id > local.id

Ref: products.category_id > category.id
Ref: products.local_id > local.id
```

## Descrição das Tabelas

### Enterprise (Empresa)
Armazena os dados da organização principal, como nome e logo. É a entidade raiz do sistema.

### Users (Usuários)
Contém as credenciais e papéis (roles) dos usuários. Cada usuário está obrigatoriamente vinculado a uma `Enterprise`.

### Local (Localidades)
Representa os pontos físicos ou áreas de operação de uma empresa. Possui horários de funcionamento (`initial_time` e `end_time`) e status de atividade.

### Cashier (Caixa)
Representa os pontos de venda ou caixas registrados em uma `Local`. Rastreia se o caixa está aberto e quem é o atendente responsável.
