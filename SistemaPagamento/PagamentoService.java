public class PagamentoService {
    
    public void realizarPagamento(PagamentoFactory factory, float valor) {
        Pagamento pagamento = factory.criarPagamento();
        String resultado = pagamento.processarPagamento(valor);
        System.out.println(resultado);
    }
}