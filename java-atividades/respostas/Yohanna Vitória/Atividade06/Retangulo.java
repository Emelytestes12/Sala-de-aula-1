public class Retangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    public void exibirResultado() {
        System.out.println("=== Retângulo ===");
        System.out.printf("Base: %.2f%n", base);
        System.out.printf("Altura: %.2f%n", altura);
        super.exibirResultado();
        System.out.println("-----------------------");
    }
}
