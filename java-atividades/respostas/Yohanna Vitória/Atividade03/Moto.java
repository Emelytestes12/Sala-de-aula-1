public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", "Corolla", 2024, 4);
        Moto moto = new Moto("Honda", "CG 160", 2023, 160);

        System.out.println("=== Dados do Carro ===");
        carro.exibirInformacoes();

        System.out.println("=== Dados da Moto ===");
        moto.exibirInformacoes();
    }
}
