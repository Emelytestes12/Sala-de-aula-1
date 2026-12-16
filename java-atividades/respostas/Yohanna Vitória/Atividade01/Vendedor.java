public class Vendedor extends Funcionario {
    private double comissao;

    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + comissao;
    }

    public void exibirDados() {
        super.exibirDados();
        System.out.println("Comissão: R$ " + comissao);
        System.out.println("Salário total: R$ " + calcularSalario());
        System.out.println("-----------------------");
    }
}
