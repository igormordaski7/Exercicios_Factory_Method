public class Main {

    public static void main(String[] args) {
        PagamentoService service = new PagamentoService();

        service.realizarPagamento(new FactoryCartaoCredito("1234578912345746"), 200);
        service.realizarPagamento(new FactoryPayPal("teste@teste.com"), 523.65f);
        service.realizarPagamento(new FactoryCriptomoeda(500), 250);
        service.realizarPagamento(new FactoryApplePay(true), 1000.00f);
    }   
}
