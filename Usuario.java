import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String id;
    private String nome;
    private String cpf;
    private String email;
    private ContaDigital conta;
    private List<Notificacao> notificacoes = new ArrayList<>();

    public Usuario(String id, String nome, String cpf, String email) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
    }

    public void cadastrar() {
        System.out.println("Usuário cadastrado com sucesso!");
    }

    public void atualizarDados(String email) {
        this.email = email;
    }

    public void visualizarNotificacoes() {
        for (Notificacao notificacao : notificacoes) {
            System.out.println(notificacao.getMensagem());
        }
    }

    public void adicionarNotificacao(Notificacao notificacao) {
        notificacoes.add(notificacao);
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public ContaDigital getConta() {
        return conta;
    }

    public void setConta(ContaDigital conta) {
        this.conta = conta;
    }
}