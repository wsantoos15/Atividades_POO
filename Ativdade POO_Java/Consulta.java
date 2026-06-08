import java.time.LocalDate;
class Consulta {
    private LocalDate data;
    private String observacao;
    private Paciente paciente;
    private Medico medico;

    public Consulta(Paciente paciente, Medico medico) {
        this.paciente = paciente;
        this.medico = medico;
    }
    public void agendarConsulta() {
        this.data = LocalDate.now();
        this.observacao = "Consulta agendada de emergência para hoje.";
    }
    public void agendarConsulta(LocalDate data) {
        this.data = data;
        this.observacao = "Consulta agendada sem observações adicionais.";
    }
    public void agendarConsulta(LocalDate data, String observacao) {
        this.data = data;
        this.observacao = observacao;
    }
    public void exibirDadosConsulta() {
        System.out.println("Consulta com Dr(a). " + medico.getnome() + " para o paciente " + paciente.getnome() + " em " + data + ". Obs: " + observacao);
    }
}