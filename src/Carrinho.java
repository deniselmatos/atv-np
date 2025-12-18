public class Carrinho {
    private FreteStrategy frete;

    public Carrinho(FreteStrategy frete) {
        this.frete = frete;
    }

    public void setFrete(FreteStrategy frete) {
        this.frete = frete;
    }

    public double calcularTotal(double valorProdutos) {
        return valorProdutos + frete.calcularFrete();
    }
}
