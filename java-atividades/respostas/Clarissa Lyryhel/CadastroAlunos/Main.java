package CadastroAlunos;

public class Main {
    public static void main(String [] args){
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Clarissa";
        aluno1.idade = 18;
        aluno1.curso = "ADS";
        aluno1.matricula = "10876";
        aluno1.exibirDados();
        Aluno aluno2 = new Aluno();
        aluno2.nome = "Gustavo";
        aluno2.idade = 20;
        aluno2.curso = "ADS";
        aluno2.matricula = "16543";
        aluno2.exibirDados();
        Aluno aluno3 = new Aluno();
        aluno3.nome = "Emanuel";
        aluno3.idade = 19;
        aluno3.curso = "ADS";
        aluno3.matricula = "12345";
        aluno3.exibirDados();
    }
}
