package bridge;

public class DescontoVestuario implements Desconto {
    @Override
    public float percentualDesconto() {
        return 0.20f;
    }
}
