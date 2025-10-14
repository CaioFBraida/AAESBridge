package bridge;

public class ProdutoPacote extends Produto {

    private int numUnidades;

    public ProdutoPacote(float precoBase) {
        super(precoBase);
    }

    public void setNumUnidades(int numUnidades) {
        this.numUnidades = numUnidades;
    }

    @Override
    public float calcularPreco() {
        return this.precoBase * this.numUnidades * (1 - this.desconto.percentualDesconto());
    }
}
