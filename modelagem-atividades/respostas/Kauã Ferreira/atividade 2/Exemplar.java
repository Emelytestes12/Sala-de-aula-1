public class Exemplar {
    private int codigo;
    private boolean disponivel = true;

    public Exemplar(int codigo) { this.codigo = codigo; }

    public int getCodigo() { return codigo; }
    public boolean isDisponivel() { return disponivel; }
    public void emprestar() { disponivel = false; }
    public void devolver() { disponivel = true; }
}