public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Civic", 2020);

        System.out.println("Modelo: " + carro.getModelo());
        carro.ligar();
    }
}
