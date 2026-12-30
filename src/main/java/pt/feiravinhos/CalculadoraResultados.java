package pt.feiravinhos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

/**
 * Calcula totais, saldo e percentagens a partir de uma lista de movimentos.
 */
public class CalculadoraResultados {
    /**
     * Soma os valores dos movimentos de um tipo.
     *
     * @param movimentos movimentos a somar (sem elementos nulos)
     * @param tipo tipo a somar
     * @return total dos movimentos desse tipo (zero se não existirem)
     * @throws NullPointerException se a lista, o tipo ou algum movimento forem nulos
     */
    public BigDecimal totalPorTipo(List<MovimentoFinanceiro> movimentos, TipoMovimento tipo) {
        Objects.requireNonNull(movimentos, "Os movimentos sao obrigatorios.");
        Objects.requireNonNull(tipo, "O tipo e obrigatorio.");
        BigDecimal totalMovimentos = BigDecimal.ZERO;
        for (MovimentoFinanceiro movimento : movimentos) {
            Objects.requireNonNull(movimento, "Nao pode haver movimentos nulos.");
            if (movimento.getTipo() == tipo) {
                totalMovimentos = totalMovimentos.add(movimento.getValor());
            }
        }
        return totalMovimentos;
    }

    /**
     * Calcula o saldo (receitas menos despesas).
     *
     * @param movimentos movimentos a considerar
     * @return o saldo, que pode ser negativo
     * @throws NullPointerException se a lista ou algum movimento forem nulos
     */
    public BigDecimal calcularSaldo(List<MovimentoFinanceiro> movimentos) {
        Objects.requireNonNull(movimentos, "Os movimentos sao obrigatorios.");
        return totalPorTipo(movimentos, TipoMovimento.RECEITA)
                .subtract(totalPorTipo(movimentos, TipoMovimento.DESPESA));
    }

    /**
     * Devolve a percentagem de despesas face as receitas, com duas casas decimais.
     * Nao havendo receitas nem despesas, devolve zero. Existindo despesas sem
     * receitas, lanca IllegalStateException por falta de denominador valido.
     *
     * @param movimentos movimentos a considerar
     * @return a percentagem de despesas face às receitas
     * @throws IllegalStateException se existirem despesas mas não receitas
     * @throws NullPointerException se a lista ou algum movimento forem nulos
     */
    public BigDecimal percentagemDespesas(List<MovimentoFinanceiro> movimentos) {
        Objects.requireNonNull(movimentos, "Os movimentos sao obrigatorios.");
        BigDecimal receitas = totalPorTipo(movimentos, TipoMovimento.RECEITA);
        BigDecimal despesas = totalPorTipo(movimentos, TipoMovimento.DESPESA);
        if (receitas.signum() == 0) {
            if (despesas.signum() == 0) {
                return new BigDecimal("0.00");
            }
            throw new IllegalStateException("Nao e possivel calcular a percentagem sem receitas.");
        }
        return despesas.multiply(new BigDecimal("100"))
                .divide(receitas, 2, RoundingMode.HALF_UP);
    }
}
