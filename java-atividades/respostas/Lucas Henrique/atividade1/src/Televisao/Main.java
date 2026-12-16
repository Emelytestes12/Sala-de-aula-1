package Televisao;

public class Main {
    public static void main(String[] args) {
        Televisao tv1 = new Televisao();
        tv1.marca = "LG";
        tv1.volume = 99;
        tv1.canal = 5;
        tv1.exibirInformacoes();

        tv1.aumentarVolume();
        tv1.aumentarVolume();
        tv1.diminuirVolume();
        tv1.mudarCanal(12);
        tv1.exibirInformacoes();
    }
}
