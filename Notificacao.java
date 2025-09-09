public class Notificacao {


public static void enviar(String mensagem, Usuario usuario) {
System.out.println("Notificação para " + usuario.getNome() + ": " + mensagem);
}
}