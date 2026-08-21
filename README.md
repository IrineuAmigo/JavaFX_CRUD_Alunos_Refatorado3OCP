# Projeto JavaFX CRUD Alunos (Refatorado)

Este projeto foi refatorado aplicando os princípios **SOLID**, boas práticas de arquitetura MVC/Layered e convenções oficiais da linguagem Java.

## Estrutura de Pacotes

```text
src/
├── java/
│   └── com/
│       └── template/
│           ├── main/
│           │   └── Main.java                 (Ponto de entrada JavaFX)
│           ├── controller/
│           │   └── MainController.java       (Gerenciamento da UI)
│           ├── service/
│           │   ├── AlunoService.java          (Interface do serviço)
│           │   └── AlunoServiceImpl.java      (Lógica de negócio e coordenação)
│           ├── validator/
│           │   ├── Validador.java             (Interface genérica OCP/ISP)
│           │   ├── NomeValidador.java
│           │   ├── EmailValidador.java
│           │   ├── TelefoneValidador.java
│           │   ├── CidadeValidador.java
│           │   └── AlunoValidatorComposite.java (Composite de validações)
│           ├── model/
│           │   └── AlunosDTO.java            (Modelo de Dados)
│           ├── dao/
│           │   └── AlunosDAO.java            (Acesso ao Banco de Dados)
│           └── util/
│               ├── Conexao.java              (Conexão PostgreSQL)
│               └── DialogUtil.java           (Diálogos visuais JavaFX)
└── resources/
    └── com/
        └── template/
            └── main.fxml                     (Interface gráfica FXML)
