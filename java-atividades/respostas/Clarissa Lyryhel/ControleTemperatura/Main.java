package ControleTemperatura;

public class Main {
    public static void main(String[] args) {

        ArCondicionado ar = new ArCondicionado();
        ar.marca = "LG";
        ar.temperatura = 22;
        ar.ligado = false;
        ar.ligar();
        ar.aumentarTemperatura();
        ar.aumentarTemperatura();
        ar.diminuirTemperatura();
        ar.mostrarInformacoes();
        ar.desligar();

    }
}
