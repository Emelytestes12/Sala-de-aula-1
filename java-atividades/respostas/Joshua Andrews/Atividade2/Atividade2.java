public class Atividade2 {

    public static void main(String[] args) {

        Cachorro cachorro1 = new Cachorro("Rex", 5, "Pastor Alemão");

        Gato gato1 = new Gato("Mimi", 3, "Branco");

        cachorro1.exibirDados();
        cachorro1.emitirSom();

        System.out.println();

        gato1.exibirDados();
        gato1.emitirSom();

    }
}

class Animal {

    private String nome;
    private int idade;

    public Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void emitirSom() {
        System.out.println("Animal emitindo som.");
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}

class Cachorro extends Animal {

    private String raca;

    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade);
        this.raca = raca;
    }

    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }

    @Override
    public void exibirDados() {
        System.out.println("=== CACHORRO ===");
        super.exibirDados();
        System.out.println("Raca: " + raca);
    }
}

class Gato extends Animal {

    private String cor;

    public Gato(String nome, int idade, String cor) {
        super(nome, idade);
        this.cor = cor;
    }

    @Override
    public void emitirSom() {
        System.out.println("Miau!");
    }

    @Override
    public void exibirDados() {
        System.out.println("=== GATO ===");
        super.exibirDados();
        System.out.println("Cor: " + cor);
    }
}