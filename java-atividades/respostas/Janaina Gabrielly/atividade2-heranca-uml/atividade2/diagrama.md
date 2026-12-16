# Diagrama UML - Atividade 2

```mermaid
classDiagram
    class Animal {
        -String nome
        -int idade
        +Animal(String nome, int idade)
        +getNome() String
        +getIdade() int
        +emitirSom() void
        +exibirDados() void
    }
    class Cachorro {
        -String raca
        +Cachorro(String nome, int idade, String raca)
        +getRaca() String
        +emitirSom() void
        +exibirDados() void
    }
    class Gato {
        -String cor
        +Gato(String nome, int idade, String cor)
        +getCor() String
        +emitirSom() void
        +exibirDados() void
    }
    Animal <|-- Cachorro
    Animal <|-- Gato
```
