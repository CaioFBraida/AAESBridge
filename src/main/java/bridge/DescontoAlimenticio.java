package bridge;

public class DescontoAlimenticio implements Desconto {
    @Override
    public float percentualDesconto() {
        return 0.10f;
    }
}
