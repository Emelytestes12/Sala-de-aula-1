package Resposta6;

// FormaGeometrica.java
public abstract class FormaGeometrica {
    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.printf("Área calculada: %.2f%n", calcularArea());
    }
}
