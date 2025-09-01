public class PagamentoPayPal implements Pagamento {
    private String emailUsuario;

    public PagamentoPayPal(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    @Override
    public String processarPagamento(float valor) {
        if (emailUsuario != null && emailUsuario.contains("@")) {
            return "Pagamento de R$" + valor + " via PayPal confirmado!";
        } else {
            return "Erro: conta PayPal inválida ou não vinculada.";
        }
    }
}