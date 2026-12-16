public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex", 4, "Labrador");
        Gato gato = new Gato("Mimi", 2, "Cinza");

        System.out.println("=== CACHORRO ===");
        cachorro.exibirDados();
        cachorro.emitirSom();

        System.out.println("\n=== GATO ===");
        gato.exibirDados();
        gato.emitirSom();
    }
}
