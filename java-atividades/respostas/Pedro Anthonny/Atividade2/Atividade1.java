//Atividade 1 — Sistema de Funcionários

class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public double calcularSalario() {
        return salario;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.printf("Salário base: R$ %.2f%n", salario);
        System.out.printf("Salário calculado: R$ %.2f%n", calcularSalario());
    }
}

class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario);
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + bonus;
    }

    @Override
    public void exibirDados() {
        System.out.println("Cargo: Gerente");
        super.exibirDados();
        System.out.printf("Bônus: R$ %.2f%n", bonus);
        System.out.println("-----------------------");
    }
}

class Vendedor extends Funcionario {
    private double comissao;

    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + comissao;
    }

    @Override
    public void exibirDados() {
        System.out.println("Cargo: Vendedor");
        super.exibirDados();
        System.out.printf("Comissão: R$ %.2f%n", comissao);
        System.out.println("-----------------------");
    }
}

public class Atividade1 {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Mendes", 5000, 1500);
        Vendedor vendedor = new Vendedor("Fernanda Lima", 2500, 800);

        gerente.exibirDados();
        vendedor.exibirDados();
    }
}
