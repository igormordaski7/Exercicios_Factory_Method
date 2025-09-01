public class PagamentoCriptomoeda implements Pagamento {
    private float saldoCarteira;

    public PagamentoCriptomoeda(float saldoCarteira) {
        this.saldoCarteira = saldoCarteira;
    }

    @Override
    public String processarPagamento(float valor) {
        if (saldoCarteira >= valor) {
            saldoCarteira -= valor; 
            return "Pagamento de R$" + valor + " em Criptomoeda realizado!";
        } else {
            return "Erro: saldo insuficiente na carteira.";
        }
    }
}