public class Pix extends Transacao implements Executavel {

    private String chaveDestino;
    private ContaDigital contaOrigem;
    private ContaDigital contaDestino;

    public Pix(String id, double valor, String chaveDestino,
               ContaDigital contaOrigem, ContaDigital contaDestino) {

        super(id, valor);
        this.chaveDestino = chaveDestino;
        this.contaOrigem = contaOrigem;
        this.contaDestino = contaDestino;
    }

    @Override
    public boolean validar() {
        return getValor() > 0
                && chaveDestino != null
                && !chaveDestino.isEmpty()
                && contaOrigem != null
                && contaDestino != null
                && contaOrigem.isAtiva()
                && contaDestino.isAtiva()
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

        contaDestino.creditar(getValor());

        contaOrigem.adicionarTransacao(this);
        contaDestino.adicionarTransacao(this);

        definirStatus("Concluído");

        return true;
    }

    public String getChaveDestino() {
        return chaveDestino;
    }
}