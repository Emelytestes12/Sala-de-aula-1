# Diagrama UML - Atividade 3

```mermaid
classDiagram
    class Veiculo {
        -String marca
        -String modelo
        -int ano
        +Veiculo(String marca, String modelo, int ano)
        +getMarca() String
        +getModelo() String
        +getAno() int
        +ligar() void
        +exibirInformacoes() void
    }
    class Carro {
        -int numeroPortas
        +Carro(String marca, String modelo, int ano, int numeroPortas)
        +getNumeroPortas() int
        +ligar() void
        +exibirInformacoes() void
    }
    class Moto {
        -int cilindradas
        +Moto(String marca, String modelo, int ano, int cilindradas)
        +getCilindradas() int
        +ligar() void
        +exibirInformacoes() void
    }
    Veiculo <|-- Carro
    Veiculo <|-- Moto
```
