public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex", 3, "Labrador");
        cachorro.exibirDados();
        cachorro.emitirSom();
        System.out.println();

        Gato gato = new Gato("Luna", 2, "Branca");
        gato.exibirDados();
        gato.emitirSom();
        System.out.println();

    }
}
