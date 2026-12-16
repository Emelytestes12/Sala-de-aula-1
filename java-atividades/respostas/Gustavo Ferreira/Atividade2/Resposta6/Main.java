package Resposta6;

// Main.java
public class Main {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(4.5);
        Retangulo retangulo = new Retangulo(6.0, 3.5);

        System.out.println("=== Círculo ===");
        circulo.exibirResultado();

        System.out.println("\n=== Retângulo ===");
        retangulo.exibirResultado();
    }
}