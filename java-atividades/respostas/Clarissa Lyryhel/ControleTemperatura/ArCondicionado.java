package ControleTemperatura;

public class ArCondicionado {
     String marca;
    int temperatura;
    boolean ligado;

    void ligar() {
        ligado = true;
        System.out.println("Ar condicionado ligado!");
    }
    void desligar() {
        ligado = false;
        System.out.println("Ar condicionado desligado!");
    }
    void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
        } else {
            System.out.println("Temperatura maxima atingida!");
        }
    }
    void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
        } else {
            System.out.println("Temperatura minima atingida!");
        }
    }
    void mostrarInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura:" + temperatura + "°");
        System.out.println("Ligado: " + ligado);
    }
}
