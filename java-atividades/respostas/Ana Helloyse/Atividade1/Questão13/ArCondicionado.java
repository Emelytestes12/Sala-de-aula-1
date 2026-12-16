package Atividade1.Questão13;

public class ArCondicionado {

    String marca;
    double temperatura;
    boolean ligado;

    public ArCondicionado(String marca, double temperatura) {
        this.marca = marca;
        this.temperatura = temperatura;
        this.ligado = false;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado desligado.");
    }

    public void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
            System.out.println("Temperatura aumentada: " + temperatura + "°C");
        } else {
            System.out.println("Temperatura máxima atingida!");
        }
    }

    public void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
            System.out.println("Temperatura diminuída: " + temperatura + "°C");
        } else {
            System.out.println("Temperatura mínima atingida!");
        }
    }

    public void mostrarInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura: " + temperatura + "°C");

        if (ligado) {
            System.out.println("Estado: Ligado");
        } else {
            System.out.println("Estado: Desligado");
        }
    }
}
