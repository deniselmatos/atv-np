public class MainStrategy {
    public static void main(String[] args) {
        Carrinho carrinho = new Carrinho(new Sedex());
        System.out.println(carrinho.calcularTotal(200));

        carrinho.setFrete(new PAC());
        System.out.println(carrinho.calcularTotal(200));
    }
}