import java.util.Scanner;


/** Classe simulando login de usuários. Futuramente pode-se integrar com banco de dados.*/
public class Login {


public static Usuario autenticar(String email, String senha) {
// Simulação de autenticação
if(email.equals("admin@hospital.com")) return new Admin("Larissa Nichetti", email);
if(email.equals("medico@hospital.com")) return new Medico("Felipe Brugnera", email);
if(email.equals("enfermeiro@hospital.com")) return new Enfermeiro("Maria Fernanda", email);
if(email.equals("recep@hospital.com")) return new Recepcionista("Felipe Fumagali", email);
if(email.equals("adm@hospital.com")) return new Administrativo("João Silva", email);
return null;
}
}