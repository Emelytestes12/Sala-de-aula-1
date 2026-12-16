public class Televisao extends Dispositivo {
    private int canal;

    public Televisao(String marca, int canal) {
        super(marca);
        this.canal = canal;
    }

    @Override
    public void ligar() {
        super.ligar();
        System.out.println("Televisão ligada no canal " + canal);
    }

    public void exibirEstado() {
        super.exibirEstado();
        System.out.println("Canal atual: " + canal);
        System.out.println("-----------------------");
    }
}
