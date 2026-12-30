package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FeiraVinhosTest {
    private static MovimentoFinanceiro movimento() {
        return new MovimentoFinanceiro("Bilhetes", TipoMovimento.RECEITA,
                CategoriaMovimento.BILHETES, new BigDecimal("10.00"), LocalDate.of(2026, 1, 1));
    }

    @Test
    void guardaONomeSemEspacosNasPontas() {
        assertEquals("Feira", new FeiraVinhos("  Feira  ").getNome());
    }

    @Test
    void rejeitaNomeNuloOuVazio() {
        assertThrows(IllegalArgumentException.class, () -> new FeiraVinhos(null));
        assertThrows(IllegalArgumentException.class, () -> new FeiraVinhos("  "));
    }

    @Test
    void adicionaMovimentos() {
        FeiraVinhos feira = new FeiraVinhos("Feira");
        feira.adicionarMovimento(movimento());
        assertEquals(1, feira.getMovimentos().size());
    }

    @Test
    void rejeitaMovimentoNulo() {
        FeiraVinhos feira = new FeiraVinhos("Feira");
        assertThrows(NullPointerException.class, () -> feira.adicionarMovimento(null));
    }

    @Test
    void listaDeMovimentosNaoPodeSerAlteradaPorFora() {
        FeiraVinhos feira = new FeiraVinhos("Feira");
        MovimentoFinanceiro movimento = movimento();
        assertThrows(UnsupportedOperationException.class,
                () -> feira.getMovimentos().add(movimento));
    }
}
