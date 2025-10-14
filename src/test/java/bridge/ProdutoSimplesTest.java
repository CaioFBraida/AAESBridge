package bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class ProdutoSimplesTest {

    @Test
    void deveRetornarPrecoProdutoSimplesComDescontoLimpeza() {
        Desconto desconto = new DescontoLimpeza();
        ProdutoSimples produto = new ProdutoSimples(1000.0f);
        produto.setDesconto(desconto);
        assertEquals(1000.0f, produto.calcularPreco(), 0.01f);
    }

    @Test
    void deveRetornarPrecoProdutoSimplesComDescontoAlimenticio() {
        Desconto desconto = new DescontoAlimenticio();
        ProdutoSimples produto = new ProdutoSimples(1000.0f);
        produto.setDesconto(desconto);
        assertEquals(1000.0f, produto.calcularPreco(), 0.01f);
    }

    @Test
    void deveRetornarPrecoProdutoSimplesComDescontoVestuario() {
        Desconto desconto = new DescontoVestuario();
        ProdutoSimples produto = new ProdutoSimples(1000.0f);
        produto.setDesconto(desconto);
        assertEquals(1000.0f, produto.calcularPreco(), 0.01f);
    }

    @Test
    void deveRetornarPrecoProdutoSimplesComDescontoEletronico() {
        Desconto desconto = new DescontoEletronico();
        ProdutoSimples produto = new ProdutoSimples(1000.0f);
        produto.setDesconto(desconto);
        assertEquals(1000.0f, produto.calcularPreco(), 0.01f);
    }
}