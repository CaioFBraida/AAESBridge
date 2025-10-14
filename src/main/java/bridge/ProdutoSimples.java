package bridge;

public class ProdutoSimples extends Produto {

    public ProdutoSimples(float precoBase) {
        super(precoBase);
    }

    @Override
    public float calcularPreco() {
        // Igual ao Administrativo do professor: retorna apenas o precoBase
        return this.precoBase;
    }
}
