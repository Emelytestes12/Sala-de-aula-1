public class Atividade1 {

    public static void main(String[] args) {

        Gerente gerente1 = new Gerente("Joao", 3000, 1000);

        Vendedor vendedor1 = new Vendedor("Maria", 2000, 500);

        gerente1.exibirDados();

        System.out.println();

        vendedor1.exibirDados();

    }
}



class Funcionario {

    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public double calcularSalario() {
        return salario;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salario: " + calcularSalario());
    }

    public double getSalario() {
        return salario;
    }

    public String getNome() {
        return nome;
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
        System.out.println("=== GERENTE ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Salario base: " + getSalario());
        System.out.println("Bonus: " + bonus);
        System.out.println("Salario final: " + calcularSalario());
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
        System.out.println("=== VENDEDOR ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Salario base: " + getSalario());
        System.out.println("Comissao: " + comissao);
        System.out.println("Salario final: " + calcularSalario());
    }
}

