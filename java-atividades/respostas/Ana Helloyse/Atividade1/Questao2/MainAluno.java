package Atividade1.Questao2;

public class MainAluno {

    public static void main(String[] args) {

        Aluno aluno1 = new Aluno();
        aluno1.nome = "Jonathan";
        aluno1.idade = 22;
        aluno1.curso = "Matemática";
        aluno1.matricula = 20241065;

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Ana";
        aluno2.idade = 19;
        aluno2.curso = "Análise e Desenvolvimento de Sistemas";
        aluno2.matricula = 20261066;

        Aluno aluno3 = new Aluno();
        aluno3.nome = "Gabriela";
        aluno3.idade = 19;
        aluno3.curso = "Engenharia de Software";
        aluno3.matricula = 20261067;

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();

    }
    
}
