# 🏦 Sistema Bancário — API REST com Spring Boot

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![H2](https://img.shields.io/badge/H2_Database-1316BF?style=for-the-badge&logo=databricks&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

API REST de um sistema bancário desenvolvida com Spring Boot, seguindo o padrão MVC em camadas. O sistema permite criar contas, realizar operações financeiras e consultar extratos com histórico automático de transações.

---

##  Arquitetura do Projeto
src/main/java/

├── model/

│   ├── ContaBancaria.java      # Entidade: titular, CPF, saldo

│   └── Transacao.java          # Entidade: tipo, valor, data/hora

├── repository/

│   ├── ContaRepository.java    # Interface JPA para ContaBancaria

│   └── TransacaoRepository.java # Interface JPA para Transacao

├── service/

│   └── ContaService.java       # Regras de negócio e validações

└── controller/

└── ContaController.java    # Endpoints da API REST

---

##  Tecnologias Utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 17 | Linguagem principal |
| Spring Boot 3.x | Framework da aplicação |
| Spring Data JPA | Persistência e repositórios |
| Hibernate Validator | Validação de CPF e campos |
| H2 Database | Banco de dados em memória |
| Maven | Gerenciador de dependências |
| Postman | Teste dos endpoints |

---

##  Como Rodar o Projeto

### Pré-requisitos
- Java 17+
- Maven 3.8+

### Passos

```bash
# Clone o repositório
git clone https://github.com/yurineves10/sistema-bancario-spring.git

# Entre na pasta
cd sistema-bancario-spring

# Rode o projeto
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`

O console do banco H2 estará disponível em `http://localhost:8080/h2-console`

>  O banco H2 roda em memória — os dados são resetados a cada reinicialização do servidor.

---

##  Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/contas` | Criar uma nova conta bancária |
| `GET` | `/contas` | Listar todas as contas |
| `PUT` | `/contas/{id}/depositar` | Depositar valor na conta |
| `PUT` | `/contas/{id}/sacar` | Sacar valor da conta |
| `POST` | `/contas/transferir` | Transferir entre contas |
| `GET` | `/contas/{id}/extrato` | Consultar extrato da conta |

---

##  Exemplos de Requisição

**Criar conta**
```json
POST /contas
{
  "titular": "João Silva",
  "cpf": "123.456.789-09",
  "saldo": 1000.00
}
```

**Depositar**
```json
PUT /contas/1/depositar
{
  "valor": 500.00
}
```

**Sacar**
```json
PUT /contas/1/sacar
{
  "valor": 200.00
}
```

**Transferir**
```json
POST /contas/transferir
{
  "idOrigem": 1,
  "idDestino": 2,
  "valor": 300.00
}
```

---

##  Regras de Negócio

- **Validação de CPF:** limpa pontos e traços automaticamente e impede CPFs duplicados
- **Proteção de saldo:** saques e transferências bloqueados se saldo insuficiente
- **Validação de valores:** rejeita valores negativos ou zerados
- **Histórico automático:** toda movimentação gera registro com tipo (DEPOSITO, SAQUE, TRANSFERENCIA), valor e data/hora
- **Extrato ordenado:** movimentações retornadas da mais recente para a mais antiga

---

##  Autor

**Yuri Neves**  
[![GitHub](https://img.shields.io/badge/GitHub-yurineves10-181717?style=flat&logo=github)](https://github.com/yurineves10)
