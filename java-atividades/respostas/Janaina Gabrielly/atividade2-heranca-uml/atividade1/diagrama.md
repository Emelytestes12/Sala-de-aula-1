# Diagrama UML - Atividade 1

```mermaid
classDiagram
    class Funcionario {
        -String nome
        -double salario
        +Funcionario(String nome, double salario)
        +getNome() String
        +getSalario() double
        +setSalario(double salario) void
        +calcularSalario() double
        +exibirDados() void
    }
    class Gerente {
        -double bonus
        +Gerente(String nome, double salario, double bonus)
        +getBonus() double
        +calcularSalario() double
        +exibirDados() void
    }
    class Vendedor {
        -double comissao
        +Vendedor(String nome, double salario, double comissao)
        +getComissao() double
        +calcularSalario() double
        +exibirDados() void
    }
    Funcionario <|-- Gerente
    Funcionario <|-- Vendedor
```
