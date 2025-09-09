public class Enfermeiro extends Usuario {


public Enfermeiro(String nome, String email) {
super(nome, email);
}


@Override
public void mostrarFuncionalidades() {
System.out.println("Enfermeiro: " + nome);
System.out.println(" - Ocupação Hospitalar");
System.out.println(" - Prontuário Eletrônico PEP");
System.out.println(" - Prescrição do Paciente");
}
}