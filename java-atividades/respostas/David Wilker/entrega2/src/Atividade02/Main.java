package Atividade02;
public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex", 4, "Labrador");
        Gato gato = new Gato("Mingau", 2, "Branco");

        cachorro.exibirDados();
        cachorro.emitirSom();

        gato.exibirDados();
        gato.emitirSom();
    }
}
