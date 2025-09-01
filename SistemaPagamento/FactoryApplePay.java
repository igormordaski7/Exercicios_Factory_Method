public class FactoryApplePay extends PagamentoFactory {
    
    private boolean dispositivoCadastrado;
    
    public FactoryApplePay(boolean dispositivoCadastrado) {
        this.dispositivoCadastrado = dispositivoCadastrado;
    }

    @Override
    public Pagamento criarPagamento() {
        return new PagamentoApplePay(dispositivoCadastrado);
    }
}