package Atividade2.Formas_Geometricas;

public abstract class FormaGeometrica {

    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.println("Área: " + calcularArea());
    }
}