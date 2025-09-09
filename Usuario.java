
public abstract class Usuario {
protected String nome;
protected String email;


public Usuario(String nome, String email) {
this.nome = nome;
this.email = email;
}
/** Método abstrato que exibe funcionalidades do usuário.*/

public abstract void mostrarFuncionalidades();


public String getNome() {
return nome;
}


public String getEmail() {
return email;
}
}