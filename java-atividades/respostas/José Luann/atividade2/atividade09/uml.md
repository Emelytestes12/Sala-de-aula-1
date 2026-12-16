# UML — Atividade 9: Sistema de Dispositivos Eletrônicos

```mermaid
classDiagram
    class Dispositivo {
        -String marca
        -boolean ligado
        +Dispositivo(marca: String)
        +getMarca() String
        +setMarca(marca: String) void
        +isLigado() boolean
        +setLigado(ligado: boolean) void
        +ligar() void
        +desligar() void
        +exibirEstado() void
    }
    class Televisao {
        -int canal
        +Televisao(marca: String, canal: int)
        +getCanal() int
        +setCanal(canal: int) void
        +ligar() void
        +exibirEstado() void
    }
    class Computador {
        -String sistemaOperacional
        +Computador(marca: String, sistemaOperacional: String)
        +getSistemaOperacional() String
        +setSistemaOperacional(sistemaOperacional: String) void
        +ligar() void
        +exibirEstado() void
    }
    Dispositivo <|-- Televisao
    Dispositivo <|-- Computador
```
