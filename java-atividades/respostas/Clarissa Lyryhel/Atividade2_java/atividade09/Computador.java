package atividade09;

public class Computador extends Dispositivo {
    private String sistemaOperacional;

    public Computador(String marca, String sistemaOperacional) {
        super(marca);
        this.sistemaOperacional = sistemaOperacional;
    }

    public String getSistemaOperacional() { return sistemaOperacional; }
    public void setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override
    public void ligar() {
        setLigado(true);
        System.out.println("Computador iniciando o sistema operacional");
    }

    @Override
    public void exibirEstado() {
        System.out.println("Dispositivo: Computador");
        super.exibirEstado();
        System.out.println("Sistema operacional: " + sistemaOperacional);
    }
}
