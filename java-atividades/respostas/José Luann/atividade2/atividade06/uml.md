# UML — Atividade 6: Sistema de Formas Geométricas

A classe abstrata e o método abstrato aparecem em itálico no UML (em Mermaid: `<<abstract>>` e o `*` após o método).

```mermaid
classDiagram
    class FormaGeometrica {
        <<abstract>>
        +calcularArea()* double
        +exibirResultado() void
    }
    class Circulo {
        -double raio
        +Circulo(raio: double)
        +getRaio() double
        +setRaio(raio: double) void
        +calcularArea() double
    }
    class Retangulo {
        -double base
        -double altura
        +Retangulo(base: double, altura: double)
        +getBase() double
        +setBase(base: double) void
        +getAltura() double
        +setAltura(altura: double) void
        +calcularArea() double
    }
    FormaGeometrica <|-- Circulo
    FormaGeometrica <|-- Retangulo
```
