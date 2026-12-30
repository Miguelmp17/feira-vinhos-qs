package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RelatorioFinanceiroTest {
    private static final String SEPARADOR = "-".repeat(42);

    private final RelatorioFinanceiro relatorio = new RelatorioFinanceiro(new CalculadoraResultados());

    @Test
    void gerarResumoApresentaReceitasDespesasESaldo() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "850.00"),
                movimento("Limpeza", TipoMovimento.DESPESA, CategoriaMovimento.LIMPEZA, "300.00"));
        assertEquals("FEIRA DE VINHOS - RESUMO FINANCEIRO\n"
                + "Receitas: 850,00 EUR\n"
                + "Despesas: 300,00 EUR\n"
                + "Saldo: 550,00 EUR\n", relatorio.gerarResumo(movimentos));
    }

    @Test
    void gerarResumoSemMovimentosApresentaZeros() {
        assertEquals("FEIRA DE VINHOS - RESUMO FINANCEIRO\n"
                + "Receitas: 0,00 EUR\n"
                + "Despesas: 0,00 EUR\n"
                + "Saldo: 0,00 EUR\n", relatorio.gerarResumo(List.of()));
    }

    @Test
    void gerarListaSemMovimentosIndicaQueEstaVazia() {
        assertEquals(SEPARADOR + "\n"
                + "Ainda nao existem movimentos registados.\n"
                + SEPARADOR + "\n", relatorio.gerarLista(List.of()));
    }

    @Test
    void gerarListaNumeraOsMovimentosEUsaOMesmoSeparadorNoInicioENoFim() {
        List<MovimentoFinanceiro> movimentos = List.of(
                movimento("Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "120.5"));
        String texto = relatorio.gerarLista(movimentos);
        assertTrue(texto.startsWith(SEPARADOR + "\n"));
        assertTrue(texto.contains("1. 2026-01-01 | RECEITA | BILHETES | Bilhetes | 120,50 EUR\n"));
        assertTrue(texto.endsWith(SEPARADOR + "\n"));
    }

    @Test
    void gerarListaRejeitaListaNula() {
        assertThrows(NullPointerException.class, () -> relatorio.gerarLista(null));
    }

    @Test
    void construtorRejeitaCalculadoraNula() {
        assertThrows(NullPointerException.class, () -> new RelatorioFinanceiro(null));
    }

    @Test
    void interpretarSaldoSemMovimentos() {
        assertEquals("Ainda nao existem movimentos.",
                relatorio.interpretarSaldo(BigDecimal.ZERO, 0, 0));
    }

    @Test
    void interpretarSaldoSoComDespesas() {
        assertEquals("A feira so apresenta despesas.",
                relatorio.interpretarSaldo(new BigDecimal("-10"), 2, 0));
    }

    @Test
    void interpretarSaldoSoComReceitas() {
        assertEquals("A feira so apresenta receitas.",
                relatorio.interpretarSaldo(new BigDecimal("10"), 2, 2));
    }

    @Test
    void interpretarSaldoPositivo() {
        assertEquals("Saldo positivo.",
                relatorio.interpretarSaldo(new BigDecimal("10"), 3, 2));
        assertEquals("Saldo positivo com atividade diversificada.",
                relatorio.interpretarSaldo(new BigDecimal("10"), 5, 2));
    }

    @Test
    void interpretarSaldoNegativo() {
        assertEquals("Saldo negativo.",
                relatorio.interpretarSaldo(new BigDecimal("-10"), 3, 2));
        assertEquals("Saldo negativo com atividade diversificada.",
                relatorio.interpretarSaldo(new BigDecimal("-10"), 5, 2));
    }

    @Test
    void interpretarSaldoEquilibrado() {
        assertEquals("Receitas e despesas equilibradas.",
                relatorio.interpretarSaldo(BigDecimal.ZERO, 2, 1));
    }

    @Test
    void interpretarSaldoRejeitaArgumentosInvalidos() {
        assertThrows(NullPointerException.class, () -> relatorio.interpretarSaldo(null, 1, 1));
        assertThrows(IllegalArgumentException.class,
                () -> relatorio.interpretarSaldo(BigDecimal.ZERO, -1, 0));
        assertThrows(IllegalArgumentException.class,
                () -> relatorio.interpretarSaldo(BigDecimal.ZERO, 1, -1));
    }

    private MovimentoFinanceiro movimento(String descricao, TipoMovimento tipo,
                                          CategoriaMovimento categoria, String valor) {
        return new MovimentoFinanceiro(descricao, tipo, categoria,
                new BigDecimal(valor), LocalDate.of(2026, 1, 1));
    }
}
