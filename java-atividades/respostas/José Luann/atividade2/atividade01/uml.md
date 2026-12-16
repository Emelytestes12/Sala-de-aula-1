# UML — Atividade 1: Sistema de Funcionários

```mermaid
classDiagram
    class Funcionario {
        -String nome
        -double salario
        +Funcionario(nome: String, salario: double)
        +getNome() String
        +setNome(nome: String) void
        +getSalario() double
        +setSalario(salario: double) void
        +calcularSalario() double
        +exibirDados() void
    }
    class Gerente {
        -double bonus
        +Gerente(nome: String, salario: double, bonus: double)
        +getBonus() double
        +setBonus(bonus: double) void
        +calcularSalario() double
        +exibirDados() void
    }
    class Vendedor {
        -double comissao
        +Vendedor(nome: String, salario: double, comissao: double)
        +getComissao() double
        +setComissao(comissao: double) void
        +calcularSalario() double
        +exibirDados() void
    }
    Funcionario <|-- Gerente
    Funcionario <|-- Vendedor
```
