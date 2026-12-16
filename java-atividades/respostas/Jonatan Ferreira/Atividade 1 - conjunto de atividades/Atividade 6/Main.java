public class Main {
    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro();
        cachorro1.nome = "Thor";
        cachorro1.raca = "Pastor Alemão";
        cachorro1.idade = 4;

        Cachorro cachorro2 = new Cachorro();
        cachorro2.nome = "Rex";
        cachorro2.raca = "Labrador";
        cachorro2.idade = 3;

        Cachorro cachorro3 = new Cachorro();
        cachorro3.nome = "Luna";
        cachorro3.raca = "Golden Retriever";
        cachorro3.idade = 2;

        cachorro1.exibirDados();
        cachorro1.latir();
        cachorro1.brincar();

        cachorro2.exibirDados();
        cachorro2.latir();
        cachorro2.brincar();

        cachorro3.exibirDados();
        cachorro3.latir();
        cachorro3.brincar();
    }
}