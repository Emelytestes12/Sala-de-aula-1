public class Main {
    public static void main(String[] args) {
        Gerente g = new Gerente("Carlos", 5000, 1500);
        Vendedor v = new Vendedor("Marcos", 2500, 800);

        g.exibirDados();
        System.out.println("Salario calculado: " + g.calcularSalario());
        System.out.println();

        v.exibirDados();
        System.out.println("Salario calculado: " + v.calcularSalario());
    }
}
