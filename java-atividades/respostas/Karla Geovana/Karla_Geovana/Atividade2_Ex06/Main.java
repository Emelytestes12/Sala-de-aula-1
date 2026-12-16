public class Main {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(3);
        Retangulo retangulo = new Retangulo(4, 5);

        System.out.println("Círculo:");
        circulo.exibirResultado();
        System.out.println("Retângulo:");
        retangulo.exibirResultado();
    }
}
