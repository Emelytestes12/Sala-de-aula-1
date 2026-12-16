package atividade02;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Malu", 3, "Salsicha");
        Gato gato = new Gato("Juru", 2, "Laranja");

        cachorro.exibirDados();
        cachorro.emitirSom();

        System.out.println();

        gato.exibirDados();
        gato.emitirSom();
    }
}