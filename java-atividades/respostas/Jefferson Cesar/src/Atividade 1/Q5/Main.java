public class Main {
    public static void main(String[] args) {
        Celular celular1 = new Celular("Samsung", "Galaxy A54", 35);
        Celular celular2 = new Celular("Motorola", "Moto G", 60);

        celular1.exibirInformacoes();
        celular1.ligar();
        celular1.carregarBateria();
        celular1.exibirInformacoes();

        System.out.println();

        celular2.exibirInformacoes();
        celular2.ligar();
        celular2.carregarBateria();
        celular2.exibirInformacoes();
    }
}
