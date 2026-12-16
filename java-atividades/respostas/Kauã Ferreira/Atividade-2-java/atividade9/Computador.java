public class Computador extends Dispositivo {
    private String sistemaOperacional;
    public Computador(String marca, boolean ligado, String so) { super(marca, ligado); this.sistemaOperacional = so; }
    public String getSistemaOperacional() { return sistemaOperacional; }
    @Override public void ligar() { super.ligar(); System.out.println("Computador iniciando o sistema operacional " + sistemaOperacional); }
}
