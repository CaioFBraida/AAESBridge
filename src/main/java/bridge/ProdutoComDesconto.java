package bridge;

public class ProdutoComDesconto extends Produto {

    public ProdutoComDesconto(float precoBase) {
        super(precoBase);
    }

    @Override
    public float calcularPreco() {
        return this.precoBase * (1 - this.desconto.percentualDesconto());
    }
}
