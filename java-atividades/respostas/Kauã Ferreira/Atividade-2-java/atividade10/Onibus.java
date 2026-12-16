public class Onibus extends Transporte {
    private double tarifa;
    public Onibus(String modelo, int capacidade, double tarifa) { super(modelo, capacidade); this.tarifa = tarifa; }
    public double getTarifa() { return tarifa; }
    @Override public void mover() { System.out.println("Ônibus transportando passageiros"); }
    @Override public void exibirInformacoes() { super.exibirInformacoes(); System.out.println("Tarifa: R$ " + tarifa); }
}
