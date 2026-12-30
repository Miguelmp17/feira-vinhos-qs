package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GestorFinanceiroTest {
    private static final LocalDate DATA = LocalDate.of(2026, 1, 1);

    private final GestorFinanceiro gestor = new GestorFinanceiro(new FeiraVinhos("Feira"));

    @Test
    void registarMovimentoRejeitaValorNegativo() {
        assertThrows(IllegalArgumentException.class, () -> gestor.registarMovimento(
                "Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES,
                new BigDecimal("-1.00"), DATA));
        assertEquals(0, gestor.listarTodos().size());
    }

    @Test
    void registarMovimentoGuardaMovimentoValido() {
        registar("Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "10.00");
        assertEquals(1, gestor.listarTodos().size());
    }

    @Test
    void registarMovimentoComTipoNuloLancaExcecao() {
        assertThrows(NullPointerException.class, () -> gestor.registarMovimento(
                "Bilhetes", null, CategoriaMovimento.BILHETES, new BigDecimal("1.00"), DATA));
    }

    @Test
    void construtorRejeitaFeiraNula() {
        assertThrows(NullPointerException.class, () -> new GestorFinanceiro(null));
    }

    @Test
    void listarTodosDevolveUmaCopia() {
        registar("Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "10.00");
        gestor.listarTodos().clear();
        assertEquals(1, gestor.listarTodos().size());
    }

    @Test
    void filtrarPorTipoDevolveApenasOsMovimentosDesseTipo() {
        registar("Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "10.00");
        registar("Limpeza", TipoMovimento.DESPESA, CategoriaMovimento.LIMPEZA, "5.00");
        List<MovimentoFinanceiro> despesas = gestor.filtrarPorTipo(TipoMovimento.DESPESA);
        assertEquals(1, despesas.size());
        assertEquals("Limpeza", despesas.get(0).getDescricao());
    }

    @Test
    void filtrarPorTipoRejeitaTipoNulo() {
        assertThrows(NullPointerException.class, () -> gestor.filtrarPorTipo(null));
    }

    @Test
    void filtrarPorTipoECategoriaAplicaOsDoisCriterios() {
        registar("Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "10.00");
        registar("Espaco", TipoMovimento.RECEITA, CategoriaMovimento.ESPACOS, "20.00");
        List<MovimentoFinanceiro> encontrados = gestor.filtrarPorTipoECategoria(
                TipoMovimento.RECEITA, CategoriaMovimento.ESPACOS);
        assertEquals(1, encontrados.size());
        assertEquals("Espaco", encontrados.get(0).getDescricao());
    }

    @Test
    void filtrarPorTipoECategoriaRejeitaArgumentosNulos() {
        assertThrows(NullPointerException.class, () -> gestor.filtrarPorTipoECategoria(
                null, CategoriaMovimento.ESPACOS));
        assertThrows(NullPointerException.class, () -> gestor.filtrarPorTipoECategoria(
                TipoMovimento.RECEITA, null));
    }

    @Test
    void pesquisarDescricaoIgnoraMaiusculasEEspacosNasPontas() {
        registar("Venda de Bilhetes", TipoMovimento.RECEITA, CategoriaMovimento.BILHETES, "10.00");
        registar("Limpeza", TipoMovimento.DESPESA, CategoriaMovimento.LIMPEZA, "5.00");
        assertEquals(1, gestor.pesquisarDescricao("  BILHETES ").size());
    }

    @Test
    void pesquisarDescricaoSemResultados() {
        registar("Limpeza", TipoMovimento.DESPESA, CategoriaMovimento.LIMPEZA, "5.00");
        assertEquals(0, gestor.pesquisarDescricao("vinho").size());
    }

    @Test
    void pesquisarDescricaoRejeitaTermoNulo() {
        assertThrows(IllegalArgumentException.class, () -> gestor.pesquisarDescricao(null));
    }

    private void registar(String descricao, TipoMovimento tipo,
                          CategoriaMovimento categoria, String valor) {
        gestor.registarMovimento(descricao, tipo, categoria, new BigDecimal(valor), DATA);
    }
}
