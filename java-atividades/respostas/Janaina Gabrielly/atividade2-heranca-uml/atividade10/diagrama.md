# Diagrama UML - Atividade 10

```mermaid
classDiagram
    class Transporte {
        -String modelo
        -int capacidadePassageiros
        +Transporte(String modelo, int capacidadePassageiros)
        +getModelo() String
        +getCapacidadePassageiros() int
        +mover() void
        +exibirInformacoes() void
    }
    class Onibus {
        -double tarifa
        +Onibus(String modelo, int capacidadePassageiros, double tarifa)
        +getTarifa() double
        +mover() void
        +exibirInformacoes() void
    }
    class Bicicleta {
        -String tipo
        +Bicicleta(String modelo, int capacidadePassageiros, String tipo)
        +getTipo() String
        +mover() void
        +exibirInformacoes() void
    }
    Transporte <|-- Onibus
    Transporte <|-- Bicicleta
```
