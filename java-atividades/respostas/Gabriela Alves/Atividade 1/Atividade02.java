public class Atividade02 {

    static class Aluno {
        String nome;
        int idade;
        String curso;
        int matricula;

        void exibirDados() {
            System.out.println("Nome: " + nome);
            System.out.println("Idade: " + idade);
            System.out.println("Curso: " + curso);
            System.out.println("Matrícula: " + matricula);
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {

        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();
        Aluno aluno3 = new Aluno();

        aluno1.nome = "Ana";
        aluno1.idade = 20;
        aluno1.curso = "Sistemas de Informação";
        aluno1.matricula = 1001;

        aluno2.nome = "Carlos";
        aluno2.idade = 22;
        aluno2.curso = "Ciência da Computação";
        aluno2.matricula = 1002;

        aluno3.nome = "Mariana";
        aluno3.idade = 19;
        aluno3.curso = "Engenharia de Software";
        aluno3.matricula = 1003;

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }
}