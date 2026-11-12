import java.time.LocalDateTime;

public abstract class Transacao {

    private String id;
    private double valor;
    private LocalDateTime data;
    private String status;

    public Transacao(String id, double valor) {
        this.id = id;
        this.valor = valor;
        this.data = LocalDateTime.now();
        this.status = "Pendente";
    }

    public abstract boolean validar();

    public abstract boolean executar();

    protected void definirStatus(String status) {
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Valor: R$ " + valor
                + " | Data: " + data
                + " | Status: " + status;
    }
}