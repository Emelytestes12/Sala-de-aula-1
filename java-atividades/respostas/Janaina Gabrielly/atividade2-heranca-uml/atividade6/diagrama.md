# Diagrama UML - Atividade 6

```mermaid
classDiagram
    class FormaGeometrica {
        <<abstract>>
        +calcularArea()* double
        +exibirResultado() void
    }
    class Circulo {
        -double raio
        +Circulo(double raio)
        +getRaio() double
        +calcularArea() double
    }
    class Retangulo {
        -double base
        -double altura
        +Retangulo(double base, double altura)
        +getBase() double
        +getAltura() double
        +calcularArea() double
    }
    FormaGeometrica <|-- Circulo
    FormaGeometrica <|-- Retangulo
```
