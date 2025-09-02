public class Professor extends Pessoa {
    private String disciplina;

    public Professor(String nome, String disciplina) {
        super(nome); 
        this.disciplina = disciplina;
    }

    @Override
    public void apresentar() {
        super.apresentar(); 
        System.out.println("Sou professor e ensino " + this.disciplina + ".");
    }
}