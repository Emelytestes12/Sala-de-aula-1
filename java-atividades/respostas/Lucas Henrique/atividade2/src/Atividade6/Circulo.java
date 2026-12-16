package Atividade6;

public class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return this.raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * this.raio * this.raio;
    }

    @Override
    public void exibirResultado() {
        System.out.println("Circulo de raio " + this.raio);
        super.exibirResultado();
    }
}
