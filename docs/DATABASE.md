# Documentação de Banco de Dados

Este documento descreve a estrutura de dados e diagramas do projeto Atrium.

## Esquema do Banco de Dados (DBML)

```dbml
Table enterprise {
  id integer [primary key]
  name varchar
  logo text
  created_at datetime
}

Table users {
  id integer [primary key]
  username varchar [unique]
  role varchar
  password varchar
  enterprise_id integer [not null]
  created_at datetime
}

Table local {
  id integer [primary key]
  name varchar
  active bool
  initial_time datetime
  end_time datetime
  enterprise_id integer [not null]
}

Table cashier {
  id integer [primary key]
  name varchar
  open bool
  attendant varchar
  local_id integer [not null]
}

Ref: users.enterprise_id > enterprise.id
Ref: local.enterprise_id > enterprise.id
Ref: cashier.local_id > local.id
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
