public class Main {

    public static void main(String[] args) {
        System.out.println("Teste Strategy - Frete ");

        Carrinho carrinho = new Carrinho(new Sedex());
        System.out.println("Total com Sedex: R$ " + carrinho.calcularTotal(200));

        carrinho.setFrete(new PAC());
        System.out.println("Total com PAC: R$ " + carrinho.calcularTotal(200));

        carrinho.setFrete(new RetiradaLoja());
        System.out.println("Total com Retirada na Loja: R$ " + carrinho.calcularTotal(200));

        System.out.println("\nTeste State - Status do pedido");

        Pedido pedido = new Pedido();

        pedido.enviar();
        pedido.pagar();
        pedido.enviar();
        pedido.cancelar();
    }
}
