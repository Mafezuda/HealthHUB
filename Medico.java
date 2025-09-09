/** Classe do perfil Médico do sistema. */
public class Medico extends Usuario {


public Medico(String nome, String email) {
super(nome, email);
}


@Override
public void mostrarFuncionalidades() {
System.out.println("Médico: " + nome);
System.out.println(" - Prontuário Eletrônico PEP");
System.out.println(" - Gestão de Exames");
System.out.println(" - Prescrição do Paciente");
}
}