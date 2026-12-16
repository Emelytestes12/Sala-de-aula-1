public class Main {
    public static void main(String [] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Pedro";
        aluno1.idade = 18;
        aluno1.curso = "engenharia";
        aluno1.matricula = "2026001";

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Maria";
        aluno2.idade = 20;
        aluno2.curso = "Direito";
        aluno2.matricula = "2026002";

        Aluno aluno3 = new Aluno();
        aluno3.nome = "Lucas";
        aluno3.idade = 19;
        aluno3.curso = "ADS";
        aluno3.matricula = "2026003";

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }

}
