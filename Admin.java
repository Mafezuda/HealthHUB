/** Classe do perfil Administrador do sistema.*/
public class Admin extends Usuario {


    public Admin(String nome, String email) {
        super(nome, email);
    }


    @Override
    public void mostrarFuncionalidades() {
        System.out.println("Admin: " + nome);
        System.out.println(" - Administração de Sistemas");
        System.out.println(" - Controle de Acesso");
        System.out.println(" - Gerenciador de Relatórios");
        System.out.println(" - Cadastros Gerais");
        System.out.println(" - Ordem de Serviço");
        System.out.println(" - Cadastros PEP");
    }
}