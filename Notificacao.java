import java.time.LocalDateTime;

public class Notificacao {

    private String id;
    private String mensagem;
    private LocalDateTime data;
    private boolean lida;
    private Usuario destinatario;

    public Notificacao(String id, String mensagem, Usuario destinatario) {
        this.id = id;
        this.mensagem = mensagem;
        this.destinatario = destinatario;
        this.data = LocalDateTime.now();
        this.lida = false;
    }

    public void enviar() {
        if (destinatario != null) {
            destinatario.adicionarNotificacao(this);
        }
    }

    public void marcarComoLida() {
        lida = true;
    }

    public String getId() {
        return id;
    }

    public String getMensagem() {
        return mensagem;
    }

    public LocalDateTime getData() {
        return data;
    }

    public boolean isLida() {
        return lida;
    }
}