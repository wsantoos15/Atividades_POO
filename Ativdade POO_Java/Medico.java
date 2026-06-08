public class Medico extends Pessoa {
    private String crm;

    public Medico(String nome, String cpf, String crm) {
        super(nome, cpf);
        this.crm = crm;
    }

    @Override
    public void exibirPerfil() {
        System.out.println("Médico: " + getnome() + " | CRM: " + crm);
    }
}
