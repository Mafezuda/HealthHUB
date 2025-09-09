public class Recepcionista extends Usuario {


public Recepcionista(String nome, String email) {
super(nome, email);
}


@Override
public void mostrarFuncionalidades() {
System.out.println("Recepcionista: " + nome);
System.out.println(" - Cadastro de paciente");
System.out.println(" - Gestão de Exames");
System.out.println(" - Chamada de senha");
}
}