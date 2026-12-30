package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculadoraResultadosTest {
    private final CalculadoraResultados calculadora = new CalculadoraResultados();

    @Test
    void totalPorTipoSomaApenasAsReceitas() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "120.00"),
                movimento("Despesa", TipoMovimento.DESPESA, CategoriaMovimento.LIMPEZA, "30.00"));
        assertEquals(0, new BigDecimal("120.00")
                .compareTo(calculadora.totalPorTipo(movimentos, TipoMovimento.RECEITA)));
    }

    @Test
    void totalPorTipoSomaApenasAsDespesas() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "120.00"),
                movimento("Despesa A", TipoMovimento.DESPESA, CategoriaMovimento.LIMPEZA, "30.00"),
                movimento("Despesa B", TipoMovimento.DESPESA, CategoriaMovimento.SEGURANCA, "20.00"));
        assertEquals(0, new BigDecimal("50.00")
                .compareTo(calculadora.totalPorTipo(movimentos, TipoMovimento.DESPESA)));
    }

    @Test
    void totalPorTipoDeListaVaziaEZero() {
        assertEquals(0, BigDecimal.ZERO
                .compareTo(calculadora.totalPorTipo(List.of(), TipoMovimento.RECEITA)));
    }

    @Test
    void calcularSaldoSubtraiDespesasAsReceitas() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA, CategoriaMovimento.ESPACOS, "90.00"),
                movimento("Despesa", TipoMovimento.DESPESA, CategoriaMovimento.SEGURANCA, "25.00"));
        assertEquals(0, new BigDecimal("65.00")
                .compareTo(calculadora.calcularSaldo(movimentos)));
    }

    @Test
    void calcularSaldoPodeSerNegativo() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA, CategoriaMovimento.ESPACOS, "10.00"),
                movimento("Despesa", TipoMovimento.DESPESA, CategoriaMovimento.SEGURANCA, "25.00"));
        assertEquals(0, new BigDecimal("-15.00")
                .compareTo(calculadora.calcularSaldo(movimentos)));
    }

    @Test
    void percentagemDespesasArredondaADuasCasasDecimais() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Receita", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "850.00"),
                movimento("Despesa", TipoMovimento.DESPESA, CategoriaMovimento.LIMPEZA, "300.00"));
        assertEquals("35.29", calculadora.percentagemDespesas(movimentos).toPlainString());
    }

    @Test
    void percentagemDespesasSemMovimentosEZero() {
        assertEquals("0.00", calculadora.percentagemDespesas(List.of()).toPlainString());
    }

    @Test
    void percentagemDespesasSemReceitasLancaExcecao() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Despesa", TipoMovimento.DESPESA, CategoriaMovimento.LIMPEZA, "30.00"));
        assertThrows(IllegalStateException.class,
                () -> calculadora.percentagemDespesas(movimentos));
    }

    @Test
    void rejeitaArgumentosNulos() {
        List<MovimentoFinanceiro> comNulo = Arrays.asList((MovimentoFinanceiro) null);
        assertThrows(NullPointerException.class,
                () -> calculadora.totalPorTipo(null, TipoMovimento.RECEITA));
        assertThrows(NullPointerException.class,
                () -> calculadora.totalPorTipo(List.of(), null));
        assertThrows(NullPointerException.class,
                () -> calculadora.totalPorTipo(comNulo, TipoMovimento.RECEITA));
        assertThrows(NullPointerException.class, () -> calculadora.calcularSaldo(null));
        assertThrows(NullPointerException.class, () -> calculadora.percentagemDespesas(null));
    }

    private MovimentoFinanceiro movimento(String descricao, TipoMovimento tipo,
                                          CategoriaMovimento categoria, String valor) {
        return new MovimentoFinanceiro(descricao, tipo, categoria,
                new BigDecimal(valor), LocalDate.of(2026, 1, 1));
    }
}
