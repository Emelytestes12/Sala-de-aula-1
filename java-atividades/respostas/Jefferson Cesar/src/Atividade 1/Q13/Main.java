public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado("Samsung", 22);

        ar.exibirInformacoes();
        ar.ligar();
        ar.aumentarTemperatura();
        ar.aumentarTemperatura();
        ar.diminuirTemperatura();
        ar.exibirInformacoes();
        ar.desligar();
        ar.exibirInformacoes();
    }
}
