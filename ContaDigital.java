import java.util.ArrayList;
import java.util.List;

public class ContaDigital {

    private String numero;
    private double saldo;
    private boolean ativa;
    private List<Transacao> historico = new ArrayList<>();

    public ContaDigital(String numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
        this.ativa = true;
    }

    public double consultarSaldo() {
        return saldo;
    }

    public void creditar(double valor) {
        if (valor > 0 && ativa) {
            saldo += valor;
        }
    }

    public boolean debitar(double valor) {
        if (valor > 0 && ativa && saldo >= valor) {
            saldo -= valor;
            return true;
        }

        return false;
    }

    public void adicionarTransacao(Transacao transacao) {
        historico.add(transacao);
    }

    public void exibirHistorico() {
        for (Transacao transacao : historico) {
            System.out.println(transacao);
        }
    }

    public String getNumero() {
        return numero;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }
}