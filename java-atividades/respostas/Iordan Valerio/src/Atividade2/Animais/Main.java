package Atividade2.Animais;

public class Main {

    public static void main(String[] args) {

        Cachorro cachorro = new Cachorro("Rex", 3, "Labrador");

        Gato gato = new Gato("Mimi", 2, "Branco");

        System.out.println("=== DADOS DO CACHORRO ===");
        cachorro.exibirDados();

        System.out.println("\n=== DADOS DO GATO ===");
        gato.exibirDados();
    }
}
