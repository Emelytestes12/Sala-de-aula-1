package Atividade6;

public abstract class FormaGeometrica {

    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.println("Area: " + String.format("%.2f", calcularArea()));
    }
}
