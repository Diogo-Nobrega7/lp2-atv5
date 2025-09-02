public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Davi", "2023001");
        Professor professor = new Professor("Diogo", "Matemática");
        Funcionario funcionario = new Funcionario("Luan", "Coordenador");

        aluno.apresentar();
        professor.apresentar();
        funcionario.apresentar();
    }
}