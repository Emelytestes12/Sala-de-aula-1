public class Main {
    public static void main(String[] args) {
        Gerente g = new Gerente("Ana", 5000, 1500);
        Vendedor v = new Vendedor("Bruno", 2500, 800);
        g.exibirDados();
        v.exibirDados();
    }
}
