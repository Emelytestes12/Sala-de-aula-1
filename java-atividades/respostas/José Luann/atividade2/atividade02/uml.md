# UML — Atividade 2: Sistema de Animais

```mermaid
classDiagram
    class Animal {
        -String nome
        -int idade
        +Animal(nome: String, idade: int)
        +getNome() String
        +setNome(nome: String) void
        +getIdade() int
        +setIdade(idade: int) void
        +emitirSom() void
        +exibirDados() void
    }
    class Cachorro {
        -String raca
        +Cachorro(nome: String, idade: int, raca: String)
        +getRaca() String
        +setRaca(raca: String) void
        +emitirSom() void
        +exibirDados() void
    }
    class Gato {
        -String cor
        +Gato(nome: String, idade: int, cor: String)
        +getCor() String
        +setCor(cor: String) void
        +emitirSom() void
        +exibirDados() void
    }
    Animal <|-- Cachorro
    Animal <|-- Gato
```
