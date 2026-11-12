import java.util.ArrayList;
import java.util.List;

public class NUbanco {

    private String nome;
    private String versao;
    private List<Usuario> usuarios = new ArrayList<>();

    public NUbanco(String nome, String versao) {
        this.nome = nome;
        this.versao = versao;
    }

    public void gerenciarUsuarios(Usuario usuario) {
        usuarios.add(usuario);
    }

    public String obterRelatorio() {

        String relatorio = "Sistema: " + nome
                + "\nVersão: " + versao
                + "\nTotal de usuários: " + usuarios.size();

        for (Usuario usuario : usuarios) {
            relatorio += "\nUsuário: " + usuario.getNome();

            if (usuario.getConta() != null) {
                relatorio += "\nSaldo: R$ "
                        + usuario.getConta().consultarSaldo();
            }
        }

        return relatorio;
    }
}