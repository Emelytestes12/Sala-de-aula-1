public class Onibus extends Transporte {
    private double tarifa;

    public Onibus(String modelo, int capacidadePassageiros, double tarifa) {
        super(modelo, capacidadePassageiros);
        this.tarifa = tarifa;
    }

    @Override
    public void mover() {
        System.out.println("Ônibus transportando passageiros");
    }

    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.printf("Tarifa: R$ %.2f%n", tarifa);
        mover();
        System.out.println("-----------------------");
    }
}
