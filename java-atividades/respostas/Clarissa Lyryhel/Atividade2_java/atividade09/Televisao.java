package atividade09;

public class Televisao extends Dispositivo {
    private int canal;

    public Televisao(String marca, int canal) {
        super(marca);
        this.canal = canal;
    }

    public int getCanal() { return canal; }
    public void setCanal(int canal) { this.canal = canal; }

    @Override
    public void ligar() {
        setLigado(true);
        System.out.println("Televisão ligada!");
    }

    @Override
    public void exibirEstado() {
        System.out.println("Dispositivo: Televisão");
        super.exibirEstado();
        System.out.println("Canal: " + canal);
    }
}
