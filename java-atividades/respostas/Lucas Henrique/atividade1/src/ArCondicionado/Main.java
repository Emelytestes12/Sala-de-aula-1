package ArCondicionado;

public class Main {
    public static void main(String[] args) {
        ArCondicionado ar1 = new ArCondicionado();
        ar1.marca = "Samsung";
        ar1.temperatura = 29;
        ar1.ligado = false;

        ar1.aumentarTemperatura();
        ar1.ligar();
        ar1.aumentarTemperatura();
        ar1.aumentarTemperatura();

        ar1.temperatura = 17;
        ar1.diminuirTemperatura();
        ar1.diminuirTemperatura();
        ar1.desligar();
    }
}
