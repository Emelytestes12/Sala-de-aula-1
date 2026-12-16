public class Main {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(5);
        Retangulo retangulo = new Retangulo(4, 6);

        System.out.println("Circulo de raio " + circulo.getRaio());
        circulo.exibirResultado();
        System.out.println();

        System.out.println("Retangulo de base " + retangulo.getBase() + " e altura " + retangulo.getAltura());
        retangulo.exibirResultado();
    }
}
