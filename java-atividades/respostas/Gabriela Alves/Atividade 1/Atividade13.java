public class Atividade13 {

    static class ArCondicionado {
        String marca;
        int temperatura;
        boolean ligado;

        void ligar() {
            ligado = true;
            System.out.println("Ar-condicionado ligado!");
        }

        void desligar() {
            ligado = false;
            System.out.println("Ar-condicionado desligado!");
        }

        void aumentarTemperatura() {
            if (temperatura < 30) {
                temperatura++;
                System.out.println("Temperatura aumentada!");
            } else {
                System.out.println("Temperatura máxima atingida!");
            }
        }

        void diminuirTemperatura() {
            if (temperatura > 16) {
                temperatura--;
                System.out.println("Temperatura diminuída!");
            } else {
                System.out.println("Temperatura mínima atingida!");
            }
        }

        void exibirInformacoes() {
            System.out.println("Marca: " + marca);
            System.out.println("Temperatura: " + temperatura + " °C");

            if (ligado == true) {
                System.out.println("Estado: Ligado");
            } else {
                System.out.println("Estado: Desligado");
            }

            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {

        ArCondicionado ar = new ArCondicionado();

        ar.marca = "Samsung";
        ar.temperatura = 24;
        ar.ligado = false;

        System.out.println("Informações iniciais:");
        ar.exibirInformacoes();

        System.out.println("Ligando o aparelho:");

        ar.ligar();

        ar.aumentarTemperatura();
        ar.aumentarTemperatura();

        ar.diminuirTemperatura();

        System.out.println("\nInformações atualizadas:");

        ar.exibirInformacoes();

        System.out.println("Desligando o aparelho:");

        ar.desligar();

        ar.exibirInformacoes();

        System.out.println("Testando limite de temperatura:");

        ar.temperatura = 30;
        ar.aumentarTemperatura();

        ar.temperatura = 16;
        ar.diminuirTemperatura();
    }
}