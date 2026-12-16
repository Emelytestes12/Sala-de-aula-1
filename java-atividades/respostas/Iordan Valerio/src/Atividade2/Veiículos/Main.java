package Atividade2.Veiículos;

public class Main {

    public static void main(String[] args) {

        Carro carro = new Carro("Toyota", "Corolla", 2024, 4);

        Moto moto = new Moto("Honda", "CG 160", 2023, 160);

        System.out.println("=== INFORMAÇÕES DO CARRO ===");
        carro.exibirInformacoes();

        System.out.println("\n=== INFORMAÇÕES DA MOTO ===");
        moto.exibirInformacoes();
    }
}
