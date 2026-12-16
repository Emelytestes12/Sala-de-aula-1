    public class ArCondicionado {

    String marca;
    int temperatura;
    boolean ligado;

    void ligar() {
        if (ligado) {
            System.out.println("O ar condicionado " + marca + " já está ligado");
        } else {
            ligado = true;
            System.out.println("O ar condicionado " + marca + " foi ligado");
        }
    }

    void desligar() {
        if (!ligado) {
            System.out.println("O ar condicionado " + marca + " já está desligado");
        } else {
            ligado = false;
            System.out.println("O ar condicionado " + marca + " foi desligado");
        }
    }

    void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho primeiro");
        } else if (temperatura < 30) {
            temperatura = temperatura + 1;
            System.out.println("Temperatura aumentada para " + temperatura + "C");
        } else {
            System.out.println("Temperatura já está no máximo");
        }
    }

    void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho primeiro");
        } else if (temperatura > 16) {
            temperatura = temperatura - 1;
            System.out.println("Temperatura diminuída para " + temperatura + "C");
        } else {
            System.out.println("Temperatura já está no mínimo");
        }
    }

    void exibirStatus() {
        System.out.println("Marca: " + marca);
        System.out.println("Estado: " + (ligado ? "Ligado" : "Desligado"));
        System.out.println("Temperatura: " + temperatura + "°C");
    }

    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado();
        ar.marca = "LG";
        ar.temperatura = 24;
        ar.ligado = false;

        ar.exibirStatus();

        ar.aumentarTemperatura(); 
        ar.ligar();
        ar.ligar();             
        ar.aumentarTemperatura();
        ar.diminuirTemperatura();


        ar.temperatura = 29;
        ar.aumentarTemperatura();
        ar.aumentarTemperatura();

        ar.temperatura = 17;
        ar.diminuirTemperatura();
        ar.diminuirTemperatura();

        ar.desligar();
        ar.exibirStatus();
    }
}  

