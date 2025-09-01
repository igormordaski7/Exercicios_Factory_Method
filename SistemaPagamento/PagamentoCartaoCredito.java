public class PagamentoCartaoCredito implements Pagamento {
    private String numeroCartao;

    public PagamentoCartaoCredito(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    @Override
    public String processarPagamento(float valor) {
        if (numeroCartao != null && numeroCartao.length() == 16) {
            return "Pagamento de R$" + valor + " com cartão de crédito aprovado!";
        } else {
            return "Erro: número de cartão inválido.";
        }
    }
}