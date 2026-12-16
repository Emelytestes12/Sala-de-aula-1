# UML — Atividade 10: Sistema de Transporte

```mermaid
classDiagram
    class Transporte {
        -String modelo
        -int capacidadePassageiros
        +Transporte(modelo: String, capacidadePassageiros: int)
        +getModelo() String
        +setModelo(modelo: String) void
        +getCapacidadePassageiros() int
        +setCapacidadePassageiros(capacidadePassageiros: int) void
        +mover() void
        +exibirInformacoes() void
    }
    class Onibus {
        -double tarifa
        +Onibus(modelo: String, capacidadePassageiros: int, tarifa: double)
        +getTarifa() double
        +setTarifa(tarifa: double) void
        +mover() void
        +exibirInformacoes() void
    }
    class Bicicleta {
        -String tipo
        +Bicicleta(modelo: String, capacidadePassageiros: int, tipo: String)
        +getTipo() String
        +setTipo(tipo: String) void
        +mover() void
        +exibirInformacoes() void
    }
    Transporte <|-- Onibus
    Transporte <|-- Bicicleta
```
