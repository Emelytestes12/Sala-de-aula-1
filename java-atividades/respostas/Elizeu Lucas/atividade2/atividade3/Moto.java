public class Moto extends Veiculo {
    private int cilindros;

    public Moto(String marca, String modelo, int ano, int cilindros) {
        super(marca, modelo, ano);
        this.cilindros = cilindros;
    }

    public int getCilindros() {
        return cilindros;
    }

    @Override
    public void ligar() {
        System.out.println("Moto ligada!");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Cilindros: " + cilindros);
    }
}
