package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MovimentoFinanceiroTest {
    private static final LocalDate DATA = LocalDate.of(2026, 1, 1);
    private static final BigDecimal VALOR = new BigDecimal("10.00");

    @Test
    void criaMovimentoValidoComTodosOsDados() {
        MovimentoFinanceiro movimento = new MovimentoFinanceiro(
                "Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, VALOR, DATA);
        assertEquals("Bilhetes", movimento.getDescricao());
        assertEquals(TipoMovimento.RECEITA, movimento.getTipo());
        assertEquals(CategoriaMovimento.BILHETES, movimento.getCategoria());
        assertEquals(VALOR, movimento.getValor());
        assertEquals(DATA, movimento.getData());
    }

    @Test
    void removeEspacosNasPontasDaDescricao() {
        MovimentoFinanceiro movimento = new MovimentoFinanceiro(
                "  Bilhetes  ", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, VALOR, DATA);
        assertEquals("Bilhetes", movimento.getDescricao());
    }

    @Test
    void rejeitaDescricaoNulaOuVazia() {
        assertThrows(IllegalArgumentException.class, () -> new MovimentoFinanceiro(
                null, TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, VALOR, DATA));
        assertThrows(IllegalArgumentException.class, () -> new MovimentoFinanceiro(
                "   ", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, VALOR, DATA));
    }

    @Test
    void rejeitaCategoriaQueNaoCorrespondeAoTipo() {
        assertThrows(IllegalArgumentException.class, () -> new MovimentoFinanceiro(
                "Limpeza", TipoMovimento.RECEITA, CategoriaMovimento.LIMPEZA, VALOR, DATA));
    }

    @Test
    void rejeitaValorZeroOuNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new MovimentoFinanceiro(
                "Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES,
                BigDecimal.ZERO, DATA));
        assertThrows(IllegalArgumentException.class, () -> new MovimentoFinanceiro(
                "Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES,
                new BigDecimal("-5"), DATA));
    }

    @Test
    void rejeitaTipoCategoriaValorOuDataNulos() {
        assertThrows(NullPointerException.class, () -> new MovimentoFinanceiro(
                "Bilhetes", null, CategoriaMovimento.BILHETES, VALOR, DATA));
        assertThrows(NullPointerException.class, () -> new MovimentoFinanceiro(
                "Bilhetes", TipoMovimento.RECEITA, null, VALOR, DATA));
        assertThrows(NullPointerException.class, () -> new MovimentoFinanceiro(
                "Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, null, DATA));
        assertThrows(NullPointerException.class, () -> new MovimentoFinanceiro(
                "Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, VALOR, null));
    }

    @Test
    void categoriasIndicamOTipoEsperado() {
        assertEquals(TipoMovimento.RECEITA, CategoriaMovimento.PATROCINIOS.getTipoEsperado());
        assertEquals(TipoMovimento.DESPESA, CategoriaMovimento.LOGISTICA.getTipoEsperado());
    }
}
