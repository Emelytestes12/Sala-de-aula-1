package Atividade2;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro("Rex", 5, "Pastor Alemao");
        cachorro1.exibirDados();
        cachorro1.emitirSom();

        System.out.println();

        Gato gato1 = new Gato("Mimi", 3, "Branca");
        gato1.exibirDados();
        gato1.emitirSom();
    }
}
