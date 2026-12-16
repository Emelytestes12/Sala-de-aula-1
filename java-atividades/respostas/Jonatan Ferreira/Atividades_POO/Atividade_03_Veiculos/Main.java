public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Fiat", "Argo", 2024, 4);
        carro.exibirInformacoes();
        carro.ligar();
        System.out.println();

        Moto moto = new Moto("Kawasaki", "Z400", 2023, 2);
        moto.exibirInformacoes();
        moto.ligar();
        System.out.println();

    }
}
