package Aluno;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Jose";
        aluno1.idade = 23;
        aluno1.curso = "Pedagogia";
        aluno1.matricula = 20264234;
        aluno1.exibirDados();

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Maria";
        aluno2.idade = 20;
        aluno2.curso = "Administração";
        aluno2.matricula = 20264235;
        aluno2.exibirDados();

        Aluno aluno3 = new Aluno();
        aluno3.nome = "Pedro";
        aluno3.idade = 22;
        aluno3.curso = "Análise e Desenvolvimento de Sistemas";
        aluno3.matricula = 20264236;
        aluno3.exibirDados();
    }
}
