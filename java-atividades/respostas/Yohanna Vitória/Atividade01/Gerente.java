public class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario);
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + bonus;
    }

    public void exibirDados() {
        super.exibirDados();
        System.out.println("Bônus: R$ " + bonus);
        System.out.println("Salário total: R$ " + calcularSalario());
        System.out.println("-----------------------");
    }
}
