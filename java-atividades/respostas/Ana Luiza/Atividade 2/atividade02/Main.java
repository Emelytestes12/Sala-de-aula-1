package atividade02;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Tobias", 4, "Salsicha");
        Gato gato = new Gato("Teresa Leticia", 1, "Cinza");

        cachorro.exibirDados();
        cachorro.emitirSom();
        System.out.println();
        gato.exibirDados();
        gato.emitirSom();
    }
}
