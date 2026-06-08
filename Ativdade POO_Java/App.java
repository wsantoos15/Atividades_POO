import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        System.out.println("SISTEMA DE GESTÃO HOSPITALAR \n");

        Medico medico = new Medico("Dr. Arnaldo Silva", "123.456.789-00", "CRM/BA 98765");
        Enfermeiro enfermeiro = new Enfermeiro("Enf. Mariana Costa", "987.654.321-11", "COREN/BA 1234");

        Paciente paciente = new Paciente("Carlos Eduardo", "111.222.333-44", "Hipertensão crônica, alergia a dipirona.");

        System.out.println("--- Perfis Cadastrados ---");
        medico.exibirPerfil();
        enfermeiro.exibirPerfil();
        paciente.exibirPerfil();
        System.out.println();

        System.out.println("--- Agendamentos de Consultas ---");

        Consulta consultaEmergencia = new Consulta(paciente, medico);
        consultaEmergencia.agendarConsulta(); 
        consultaEmergencia.exibirDadosConsulta();

        Consulta consultaRotina = new Consulta(paciente, medico);
        LocalDate dataFutura = LocalDate.now().plusDays(7); // Consulta para daqui a 7 dias
        consultaRotina.agendarConsulta(dataFutura);
        consultaRotina.exibirDadosConsulta();

        Consulta consultaEspecial = new Consulta(paciente, medico);
        LocalDate dataEspecial = LocalDate.now().plusDays(15);
        consultaEspecial.agendarConsulta(dataEspecial, "Retorno para avaliação de exames laboratoriais.");
        consultaEspecial.exibirDadosConsulta();
        
        System.out.println("\n=======================================");
    }
}