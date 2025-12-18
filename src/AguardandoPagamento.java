public class AguardandoPagamento implements EstadoPedido{
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento realizado.");
        pedido.setEstado(new Pago());
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Erro: pedido não foi pago.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado.");
    }
}
