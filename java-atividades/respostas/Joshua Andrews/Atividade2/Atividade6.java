public class Atividade6 {

    public static void main(String[] args) {

        Circulo circulo1 = new Circulo(5);

        Retangulo retangulo1 = new Retangulo(10, 5);

        circulo1.exibirResultado();

        System.out.println();

        retangulo1.exibirResultado();

    }
}

abstract class FormaGeometrica {

    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.println("Area: " + calcularArea());
    }
}

class Circulo extends FormaGeometrica {

    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public void exibirResultado() {
        System.out.println("=== CIRCULO ===");
        System.out.println("Raio: " + raio);
        System.out.println("Area: " + calcularArea());
    }
}

class Retangulo extends FormaGeometrica {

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

    @Override
    public void exibirResultado() {
        System.out.println("=== RETANGULO ===");
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Area: " + calcularArea());
    }
}