package interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {

    @Test
    void deveCalcularPrecoFinalComDesconto() {
        Produto produto = new Produto();
        produto.setPrecoBase(100.0);
        produto.setPercentualDesconto(10.0);

        assertEquals(90.0, produto.calcularPrecoFinal());
    }

}
