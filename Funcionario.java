public class Funcionario extends Pessoa {
    private String cargo;

    public Funcionario(String nome, String cargo) {
        super(nome); 
        this.cargo = cargo;
    }

    @Override
    public void apresentar() {
        super.apresentar(); 
        System.out.println("Sou funcionário e meu cargo é " + this.cargo + ".");
    }
}