public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() { return nome; }
    public double getSalario() { return salario; }
    public void setNome(String nome) { this.nome = nome; }
    public void setSalario(double salario) {
        if (salario >= 0) this.salario = salario;
    }

    public double calcularSalario() {
        return salario;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.printf("Salário calculado: R$ %.2f%n", calcularSalario());
    }
}
