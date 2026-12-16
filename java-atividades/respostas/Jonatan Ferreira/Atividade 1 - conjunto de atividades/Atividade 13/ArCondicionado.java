public class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado = false;

    void ligar() {
        if (ligado == false) {
            ligado = true;
            System.out.println("Ar-condicionado ligado!");
        } else {
            System.out.println("O aparelho já está ligado!");
        }
    }

    void desligar() {
        if (ligado == true) {
            ligado = false;
            System.out.println("Ar-condicionado desligado!");
        } else {
            System.out.println("O aparelho já está desligado!");
        }
    }

    void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
            System.out.println("Temperatura: " + temperatura + "°C");
        } else {
            System.out.println("Temperatura máxima atingida!");
        }
    }

    void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
            System.out.println("Temperatura: " + temperatura + "°C");
        } else {
            System.out.println("Temperatura mínima atingida!");
        }
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura: " + temperatura + "°C");
        System.out.println("Ligado: " + ligado);
        System.out.println("--------------------");
    }
}