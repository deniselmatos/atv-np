public class Enviado implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pedido já foi enviado e não pode ser pago novamente");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Pedido já foi enviado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Erro: não é possível cancelar um pedido enviado.");
    }
}
