package bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoComDescontoTest {

    @Test
    void deveRetornarPrecoProdutoComDescontoLimpeza() {
        Desconto desconto = new DescontoLimpeza();
        ProdutoComDesconto produto = new ProdutoComDesconto(2000.0f);
        produto.setDesconto(desconto);
        assertEquals(2000.0f, produto.calcularPreco(), 0.01f);
    }

    @Test
    void deveRetornarPrecoProdutoComDescontoAlimenticio() {
        Desconto desconto = new DescontoAlimenticio();
        ProdutoComDesconto produto = new ProdutoComDesconto(2000.0f);
        produto.setDesconto(desconto);
        assertEquals(1800.0f, produto.calcularPreco(), 0.01f);
    }

    @Test
    void deveRetornarPrecoProdutoComDescontoVestuario() {
        Desconto desconto = new DescontoVestuario();
        ProdutoComDesconto produto = new ProdutoComDesconto(2000.0f);
        produto.setDesconto(desconto);
        assertEquals(1600.0f, produto.calcularPreco(), 0.01f);
    }

    @Test
    void deveRetornarPrecoProdutoComDescontoEletronico() {
        Desconto desconto = new DescontoEletronico();
        ProdutoComDesconto produto = new ProdutoComDesconto(2000.0f);
        produto.setDesconto(desconto);
        assertEquals(1400.0f, produto.calcularPreco(), 0.01f);
    }

}