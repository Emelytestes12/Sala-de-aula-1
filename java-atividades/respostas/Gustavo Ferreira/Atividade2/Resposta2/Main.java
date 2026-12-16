package Resposta2;

 // Main.java
public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Thor", 3, "Golden Retriever");
        Gato gato = new Gato("Lua", 2, "Cinza");

        System.out.println("=== Cachorro ===");
        cachorro.exibirDados();
        cachorro.emitirSom();

        System.out.println("\n=== Gato ===");
        gato.exibirDados();
        gato.emitirSom();
    }
} 
    
