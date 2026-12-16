public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Fiat Uno", 2015);

        System.out.println("Modelo: " + carro.getModelo());
        carro.ligar();
    }
}
