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
        System.out.println(nome + " esta latindo: Au au!");
    }

    public void brincar() {
        System.out.println(nome + " esta brincando.");
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Raca: " + raca);
        System.out.println("Idade: " + idade);
        System.out.println();
    }
}
