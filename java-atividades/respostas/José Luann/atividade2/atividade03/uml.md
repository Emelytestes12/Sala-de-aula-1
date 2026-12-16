# UML — Atividade 3: Sistema de Veículos

```mermaid
classDiagram
    class Veiculo {
        -String marca
        -String modelo
        -int ano
        +Veiculo(marca: String, modelo: String, ano: int)
        +getMarca() String
        +setMarca(marca: String) void
        +getModelo() String
        +setModelo(modelo: String) void
        +getAno() int
        +setAno(ano: int) void
        +ligar() void
        +exibirInformacoes() void
    }
    class Carro {
        -int numeroPortas
        +Carro(marca: String, modelo: String, ano: int, numeroPortas: int)
        +getNumeroPortas() int
        +setNumeroPortas(numeroPortas: int) void
        +ligar() void
        +exibirInformacoes() void
    }
    class Moto {
        -int cilindradas
        +Moto(marca: String, modelo: String, ano: int, cilindradas: int)
        +getCilindradas() int
        +setCilindradas(cilindradas: int) void
        +ligar() void
        +exibirInformacoes() void
    }
    Veiculo <|-- Carro
    Veiculo <|-- Moto
```
