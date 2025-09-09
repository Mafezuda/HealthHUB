public class Administrativo extends Usuario {


public Administrativo(String nome, String email) {
super(nome, email);
}


@Override
public void mostrarFuncionalidades() {
System.out.println("Administrativo: " + nome);
System.out.println(" - Gestão de Recursos");
System.out.println(" - Gerenciador de Relatórios");
System.out.println(" - Aditivo de Contrato");
}
}