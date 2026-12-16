public class Circulo extends FormaGeometrica {
    private double raio;
    private static final double PI = 3.14159;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return PI * raio * raio;
    }

    public void exibirResultado() {
        System.out.println("=== Círculo ===");
        System.out.printf("Raio: %.2f%n", raio);
        super.exibirResultado();
        System.out.println("-----------------------");
    }
}
