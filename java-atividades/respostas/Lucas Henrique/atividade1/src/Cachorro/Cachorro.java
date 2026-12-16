package Cachorro;

class Cachorro {
    String nome;
    String raca;
    int idade;

    void latir() {
        System.out.println(this.nome + " esta latindo: Au au!");
    }

    void brincar() {
        System.out.println(this.nome + " esta brincando com a bolinha.");
    }

    void exibirDados() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Raca: " + this.raca);
        System.out.println("Idade: " + this.idade + " anos");
    }
}
