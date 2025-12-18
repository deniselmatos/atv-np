public class MainState {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.enviar();
        pedido.pagar();
        pedido.enviar();
        pedido.cancelar();
    }
}
