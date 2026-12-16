package Cachorro;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro();
        cachorro1.nome = "Rex";
        cachorro1.raca = "Pastor Alemao";
        cachorro1.idade = 5;
        cachorro1.exibirDados();
        cachorro1.latir();
        cachorro1.brincar();

        Cachorro cachorro2 = new Cachorro();
        cachorro2.nome = "Thor";
        cachorro2.raca = "Labrador";
        cachorro2.idade = 3;
        cachorro2.exibirDados();
        cachorro2.latir();
        cachorro2.brincar();

        Cachorro cachorro3 = new Cachorro();
        cachorro3.nome = "Mel";
        cachorro3.raca = "Vira-lata";
        cachorro3.idade = 2;
        cachorro3.exibirDados();
        cachorro3.latir();
        cachorro3.brincar();
    }
}
