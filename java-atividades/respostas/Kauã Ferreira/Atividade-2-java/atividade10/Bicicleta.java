public class Bicicleta extends Transporte {
    private String tipo;
    public Bicicleta(String modelo, int capacidade, String tipo) { super(modelo, capacidade); this.tipo = tipo; }
    public String getTipo() { return tipo; }
    @Override public void mover() { System.out.println("Bicicleta em movimento"); }
    @Override public void exibirInformacoes() { super.exibirInformacoes(); System.out.println("Tipo: " + tipo); }
}
