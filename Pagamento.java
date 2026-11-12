public class Pagamento extends Transacao implements Executavel {

    private String recebedor;
    private String descricao;
    private ContaDigital contaOrigem;

    public Pagamento(String id, double valor, String recebedor,
                     String descricao, ContaDigital contaOrigem) {

        super(id, valor);
        this.recebedor = recebedor;
        this.descricao = descricao;
        this.contaOrigem = contaOrigem;
    }

    @Override
    public boolean validar() {
        return getValor() > 0
                && recebedor != null
                && !recebedor.isEmpty()
                && descricao != null
                && !descricao.isEmpty()
                && contaOrigem != null
                && contaOrigem.isAtiva()
                && contaOrigem.consultarSaldo() >= getValor();
    }

    @Override
    public boolean executar() {

        if (!validar()) {
            definirStatus("Recusado");
            return false;
        }

        if (!contaOrigem.debitar(getValor())) {
            definirStatus("Recusado");
            return false;
        }

        contaOrigem.adicionarTransacao(this);

        definirStatus("Concluído");

        return true;
    }

    public String getRecebedor() {
        return recebedor;
    }

    public String getDescricao() {
        return descricao;
    }
}