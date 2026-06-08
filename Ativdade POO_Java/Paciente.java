public class Paciente extends Pessoa {
    private Prontuario prontuario;

    public Paciente(String nome, String cpf, String historicoInicial) {
        super(nome, cpf);
        this.prontuario = new Prontuario(historicoInicial);
    }
    @Override
    public void exibirPerfil() {
        System.out.println("Paciente: " + getnome() + " | Prontuário: " + prontuario.getHistorico());
    }
}
