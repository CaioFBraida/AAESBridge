package bridge;

public class DescontoEletronico implements Desconto {
    @Override
    public float percentualDesconto() {
        return 0.30f;
    }
}