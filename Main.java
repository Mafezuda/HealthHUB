import java.util.Scanner;


/** Classe principal para teste do sistema. */
public class Main {


public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("=== Login ===");
System.out.print("Email: ");
String email = sc.nextLine();
System.out.print("Senha: ");
String senha = sc.nextLine();


Usuario usuario = Login.autenticar(email, senha);
if(usuario == null) {
System.out.println("Usuário ou senha inválidos.");
return;
}


usuario.mostrarFuncionalidades();
Notificacao.enviar("Bem-vindo ao sistema!", usuario);


System.out.println("\nAções futuras: mudar perfil, abrir prontuário, etc.");
}
}