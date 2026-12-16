package atividade06_Cachorro;

public class Cachorro {
    private String nome;
    private String raca;
    private int idade;

    public Cachorro(String nome, String raca, int idade) {
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
    }

    public void latir() {
        System.out.println(nome + " está latindo: Au au!");
    }

    public void brincar() {
        System.out.println(nome + " está brincando com a bolinha.");
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome + " | Raça: " + raca + " | Idade: " + idade + " ano(s)");
    }

    public static void main(String[] args) {
        Cachorro c1 = new Cachorro("Rex", "Pastor Alemão", 5);
        Cachorro c2 = new Cachorro("Mel", "Golden Retriever", 3);
        Cachorro c3 = new Cachorro("Thor", "Poodle", 2);

        Cachorro[] cachorros = {c1, c2, c3};
        for (Cachorro c : cachorros) {
            c.latir();
            c.brincar();
            c.exibirDados();
            System.out.println("---------------------------");
        }
    }
}
