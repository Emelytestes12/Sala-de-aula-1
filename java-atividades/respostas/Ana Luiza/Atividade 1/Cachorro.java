public class Cachorro {
    String nome;
    String raca;
    int idade;

    void latir() {
        System.out.println(nome + " esta latindo: Au Au Au!");
    }
    void brincar() {
        System.out.println(nome + " esta brincando");
    }
    void exibirDados(){
        System.out.println("Nome: " + nome);
        System.out.println("Raça: " + raca);
        System.out.println("Idade: " + idade + " anos");
    }
    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro();
        cachorro1.nome = "Sunshine";
        cachorro1.raca = "Golden retriver";
        cachorro1.idade = 4;

        Cachorro cachorro2 = new Cachorro();
        cachorro2.nome = "Buck";
        cachorro2.raca = "Vira-lata";
        cachorro2.idade = 3;

        Cachorro cachorro3 = new Cachorro();
        cachorro3.nome = "Gustavo";
        cachorro3.raca = "Pug";
        cachorro3.idade = 2;

        cachorro1.latir();
        cachorro1.brincar();

        cachorro2.latir();
        cachorro2.brincar();

        cachorro3.latir();
        cachorro3.brincar();

        cachorro1.exibirDados();
        cachorro2.exibirDados();
        cachorro3.exibirDados();
    }
}
