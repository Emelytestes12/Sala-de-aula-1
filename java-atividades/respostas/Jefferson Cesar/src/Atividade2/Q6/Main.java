public class Main {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(3.0);
        Retangulo retangulo = new Retangulo(5.0, 4.0);

        System.out.println("=== CÍRCULO ===");
        circulo.exibirResultado();

        System.out.println("\n=== RETÂNGULO ===");
        retangulo.exibirResultado();
    }
}
