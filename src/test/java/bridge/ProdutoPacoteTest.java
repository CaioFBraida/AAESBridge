package bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoPacoteTest {

    @Test
    void deveRetornarPrecoProdutoPacoteComDescontoLimpeza() {

        Desconto desconto = new DescontoLimpeza();
        ProdutoPacote produto = new ProdutoPacote(50.0f);
        produto.setDesconto(desconto);
        produto.setNumUnidades(2);
        assertEquals(100.0f, produto.calcularPreco(), 0.01f);
    }

    @Test
    void deveRetornarPrecoProdutoPacoteComDescontoAlimenticio() {
        Desconto desconto = new DescontoAlimenticio();
        ProdutoPacote produto = new ProdutoPacote(50.0f);
        produto.setDesconto(desconto);
        produto.setNumUnidades(2);
        assertEquals(90.0f, produto.calcularPreco(), 0.01f);
    }

    @Test
    void deveRetornarPrecoProdutoPacoteComDescontoVestuario() {
        Desconto desconto = new DescontoVestuario();
        ProdutoPacote produto = new ProdutoPacote(50.0f);
        produto.setDesconto(desconto);
        produto.setNumUnidades(2);
        assertEquals(80.0f, produto.calcularPreco(), 0.01f);
    }

    @Test
    void deveRetornarPrecoProdutoPacoteComDescontoEletronico() {
        Desconto desconto = new DescontoEletronico();
        ProdutoPacote produto = new ProdutoPacote(50.0f);
        produto.setDesconto(desconto);
        produto.setNumUnidades(2);
        assertEquals(70.0f, produto.calcularPreco(), 0.01f);
    }

}
