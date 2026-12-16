public class Main {

    public static void main(String[] args) {

        Carro carro = new Carro("Corolla", 2026);

        System.out.println(carro.getModelo());
        carro.ligar();
    }
}