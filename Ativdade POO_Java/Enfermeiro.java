public class Enfermeiro extends Pessoa {
    private String coren;

    public Enfermeiro(String nome, String cpf, String coren){
        super(nome, cpf);
        this.coren = coren;
    }
    @Override
    public void exibirPerfil() {
        System.out.println("Enfermeiro: " + getnome() + " | COREN: " + coren);
    }
    
}
