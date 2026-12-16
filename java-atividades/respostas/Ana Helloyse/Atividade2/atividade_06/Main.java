public class Main {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(5.0);
        Retangulo retangulo = new Retangulo(4.0, 6.0);

        System.out.println("Raio do círculo: " + circulo.getRaio());
        circulo.exibirResultado();

        System.out.println();
        System.out.println("Base do retângulo: " + retangulo.getBase());
        System.out.println("Altura do retângulo: " + retangulo.getAltura());
        retangulo.exibirResultado();
    }
}
