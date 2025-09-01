public class FactoryCriptomoeda extends PagamentoFactory {
    
    private float saldoCarteira;
    
    public FactoryCriptomoeda(float saldoCarteira) {
        this.saldoCarteira = saldoCarteira;
    }

    @Override
    public Pagamento criarPagamento() {
        return new PagamentoCriptomoeda(saldoCarteira);
    }
}