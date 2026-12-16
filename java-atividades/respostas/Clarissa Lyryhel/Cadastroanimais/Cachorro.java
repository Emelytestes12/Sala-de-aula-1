package Cadastroanimais;

public class Cachorro {
    String nome;
    String raca;
    int idade;
    
    void exibirDados(){
        System.out.println("Nome: " + nome);
        System.out.println("Raça: " + raca);
        System.out.println("Idade:" + idade);

    }
    void latir(){
        System.out.println(nome + " está latindo" );
   }
   void brincar(){
    System.out.println(nome + " Está brincando");
   }
}
