public class RetiradaLoja implements FreteStrategy {
    @Override
    public double calcularFrete() {
        return 0.0;
    }

    @Override
    public String toString() {
        return "Retirada na Loja";
    }
}
