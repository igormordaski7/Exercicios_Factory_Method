public class PagamentoApplePay implements Pagamento {
    private boolean dispositivoCadastrado;

    public PagamentoApplePay(boolean dispositivoCadastrado) {
        this.dispositivoCadastrado = dispositivoCadastrado;
    }

    @Override
    public String processarPagamento(float valor) {
        if (dispositivoCadastrado) {
            return "Pagamento de R$" + valor + " via Apple Pay confirmado!";
        } else {
            return "Erro: dispositivo não cadastrado no Apple Pay.";
        }
    }
}
