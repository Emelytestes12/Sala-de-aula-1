//Atividade 6 — Formas Geométricas

abstract class FormaGeometrica {
    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.printf("Área: %.2f%n", calcularArea());
    }
}

class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        super();
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public void exibirResultado() {
        System.out.println("Forma: Círculo (raio = " + raio + ")");
        super.exibirResultado();
        System.out.println("-----------------------");
    }
}

class Retangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        super();
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public void exibirResultado() {
        System.out.println("Forma: Retângulo (base = " + base + ", altura = " + altura + ")");
        super.exibirResultado();
        System.out.println("-----------------------");
    }
}

public class Atividade6 {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(5);
        Retangulo retangulo = new Retangulo(8, 4);

        circulo.exibirResultado();
        retangulo.exibirResultado();
    }
}