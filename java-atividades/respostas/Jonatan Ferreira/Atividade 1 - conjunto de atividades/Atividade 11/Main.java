public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao();

        tv.marca = "Samsung";
        tv.volume = 50;
        tv.canal = 5;

        tv.exibirInformacoes();

        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.diminuirVolume();
        tv.mudarCanal(10);

        tv.exibirInformacoes();

        tv.volume = 100;
        tv.aumentarVolume();

        tv.volume = 0;
        tv.diminuirVolume();
    }
}