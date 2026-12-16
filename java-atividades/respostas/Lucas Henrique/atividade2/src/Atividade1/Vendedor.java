package Atividade1;

public class Vendedor extends Funcionario {
    private double comissao;

    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        this.comissao = comissao;
    }

    public double getComissao() {
        return this.comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + this.comissao;
    }

    @Override
    public void exibirDados() {
        System.out.println("Cargo: Vendedor");
        super.exibirDados();
        System.out.println("Comissao: R$" + this.comissao);
        System.out.println("Salario final: R$" + calcularSalario());
    }
}
