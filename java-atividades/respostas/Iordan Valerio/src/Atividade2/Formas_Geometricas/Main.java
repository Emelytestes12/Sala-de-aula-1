package Atividade2.Formas_Geometricas;

public class Main {

    public static void main(String[] args) {

        Circulo circulo = new Circulo(3);

        Retangulo retangulo = new Retangulo(5, 4);

        System.out.println("=== CÍRCULO ===");
        circulo.exibirResultado();

        System.out.println("\n=== RETÂNGULO ===");
        retangulo.exibirResultado();

    }
}
