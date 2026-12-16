public class Cachorro extends Animal {
    private String raca;

    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade);
        this.raca = raca;
    }

    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }

    public void exibirDados() {
        super.exibirDados();
        System.out.println("Raça: " + raca);
        System.out.print("Som: ");
        emitirSom();
        System.out.println("-----------------------");
    }
}
