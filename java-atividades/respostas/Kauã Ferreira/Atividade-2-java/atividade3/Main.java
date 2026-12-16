public class Main {
    public static void main(String[] args) {
        Carro c = new Carro("Fiat", "Argo", 2022, 4);
        Moto m = new Moto("Honda", "CG", 2021, 160);
        c.exibirInformacoes(); c.ligar();
        m.exibirInformacoes(); m.ligar();
    }
}
