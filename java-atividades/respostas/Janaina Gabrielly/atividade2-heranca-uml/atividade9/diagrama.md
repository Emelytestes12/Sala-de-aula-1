# Diagrama UML - Atividade 9

```mermaid
classDiagram
    class Dispositivo {
        -String marca
        -boolean ligado
        +Dispositivo(String marca, boolean ligado)
        +getMarca() String
        +isLigado() boolean
        +ligar() void
        +desligar() void
        +exibirEstado() void
    }
    class Televisao {
        -int canal
        +Televisao(String marca, boolean ligado, int canal)
        +getCanal() int
        +ligar() void
    }
    class Computador {
        -String sistemaOperacional
        +Computador(String marca, boolean ligado, String sistemaOperacional)
        +getSistemaOperacional() String
        +ligar() void
    }
    Dispositivo <|-- Televisao
    Dispositivo <|-- Computador
```
