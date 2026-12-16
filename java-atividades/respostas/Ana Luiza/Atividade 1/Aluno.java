public class Aluno {

    String nome;
    int idade;
    String curso;
    int matricula;

    void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println("Matricula: " + matricula);
    }

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Ana Luiza";
        aluno1.idade = 19;
        aluno1.curso = "Análise e desenvolvimento de sistemas";
        aluno1.matricula = 3008;

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Kauã Ferreira";
        aluno2.idade = 19;
        aluno2.curso = "Análise e desenvolvimento de sistemas";
        aluno2.matricula = 1102;

        Aluno aluno3 = new Aluno();
        aluno3.nome = "Reuel Rodrigues";
        aluno3.idade = 18;
        aluno3.curso = "Análise e desenvolvimento de sistemas";
        aluno3.matricula = 2604;

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }
}