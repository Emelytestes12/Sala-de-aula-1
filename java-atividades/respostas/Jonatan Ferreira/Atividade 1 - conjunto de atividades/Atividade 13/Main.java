public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado();

        ar.marca = "LG";
        ar.temperatura = 24;

        ar.exibirInformacoes();

        ar.ligar();

        ar.aumentarTemperatura();
        ar.aumentarTemperatura();
        ar.diminuirTemperatura();

        ar.exibirInformacoes();

        ar.temperatura = 30;
        ar.aumentarTemperatura();

        ar.temperatura = 16;
        ar.diminuirTemperatura();

        ar.desligar();
        ar.exibirInformacoes();
    }
}