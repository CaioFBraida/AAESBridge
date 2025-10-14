package bridge;

public abstract class Produto {

    protected Desconto desconto;
    protected float precoBase;

    public Produto(float precoBase) {
        this.precoBase = precoBase;
    }

    public void setDesconto(Desconto desconto) {
        this.desconto = desconto;
    }

    public void setPrecoBase(float precoBase) {
        this.precoBase = precoBase;
    }

    public abstract float calcularPreco();
}
