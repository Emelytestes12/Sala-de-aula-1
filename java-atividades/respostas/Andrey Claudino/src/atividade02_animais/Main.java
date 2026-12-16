package atividade02_animais;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex", 5, "Pastor Alemão");
        Gato gato = new Gato("Mimi", 3, "Cinza");

        System.out.println("=== Cachorro ===");
        cachorro.exibirDados();
        cachorro.emitirSom();

        System.out.println();
        System.out.println("=== Gato ===");
        gato.exibirDados();
        gato.emitirSom();
    }
}
