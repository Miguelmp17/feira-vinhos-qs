package pt.feiravinhos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

/**
 * Gera os textos de resumo, listagem e interpretação financeira apresentados ao utilizador.
 */
public class RelatorioFinanceiro {
    private static final String TEXTO_CABECALHO = "FEIRA DE VINHOS - RESUMO FINANCEIRO";
    private static final int LARGURA_SEPARADOR = 42;
    private static final String SEPARADOR = "-".repeat(LARGURA_SEPARADOR);
    private static final int LIMITE_ATIVIDADE_DIVERSIFICADA = 3;
    private final CalculadoraResultados calculadora;

    /**
     * Cria um relatório que usa a calculadora indicada.
     *
     * @param calculadora calculadora de totais e saldo
     * @throws NullPointerException se a calculadora for nula
     */
    public RelatorioFinanceiro(CalculadoraResultados calculadora) {
        this.calculadora = Objects.requireNonNull(calculadora, "Calculadora obrigatoria.");
    }

    /**
     * Gera o resumo financeiro com receitas, despesas e saldo.
     *
     * @param movimentos movimentos a resumir
     * @return texto do resumo, terminado em nova linha
     */
    public String gerarResumo(List<MovimentoFinanceiro> movimentos) {
        BigDecimal receitas = calculadora.totalPorTipo(movimentos, TipoMovimento.RECEITA);
        BigDecimal despesas = calculadora.totalPorTipo(movimentos, TipoMovimento.DESPESA);
        BigDecimal saldo = calculadora.calcularSaldo(movimentos);
        return TEXTO_CABECALHO + "\n"
                + "Receitas: " + moeda(receitas) + "\n"
                + "Despesas: " + moeda(despesas) + "\n"
                + "Saldo: " + moeda(saldo) + "\n";
    }

    /**
     * Gera a lista numerada de movimentos, entre dois separadores iguais.
     *
     * @param movimentos movimentos a listar
     * @return texto da lista
     * @throws NullPointerException se a lista for nula
     */
    public String gerarLista(List<MovimentoFinanceiro> movimentos) {
        Objects.requireNonNull(movimentos, "A lista e obrigatoria.");
        StringBuilder texto = new StringBuilder();
        texto.append(SEPARADOR).append("\n");
        if (movimentos.isEmpty()) {
            texto.append("Ainda nao existem movimentos registados.\n");
        }
        for (int i = 0; i < movimentos.size(); i++) {
            MovimentoFinanceiro m = movimentos.get(i);
            texto.append(i + 1).append(". ")
                    .append(m.getData()).append(" | ")
                    .append(m.getTipo()).append(" | ")
                    .append(m.getCategoria()).append(" | ")
                    .append(m.getDescricao()).append(" | ")
                    .append(moeda(m.getValor())).append("\n");
        }
        texto.append(SEPARADOR).append("\n");
        return texto.toString();
    }

    /**
     * Interpreta o saldo em linguagem corrente.
     *
     * @param saldo saldo a interpretar
     * @param numeroMovimentos número total de movimentos
     * @param numeroReceitas número de movimentos que são receitas
     * @return frase que descreve a situação financeira
     * @throws NullPointerException se o saldo for nulo
     * @throws IllegalArgumentException se alguma contagem for negativa
     */
    public String interpretarSaldo(BigDecimal saldo, int numeroMovimentos, int numeroReceitas) {
        Objects.requireNonNull(saldo, "O saldo e obrigatorio.");
        if (numeroMovimentos < 0 || numeroReceitas < 0) {
            throw new IllegalArgumentException("Contagens negativas.");
        }
        if (numeroMovimentos == 0) {
            return "Ainda nao existem movimentos.";
        }
        if (numeroReceitas == 0 && saldo.signum() < 0) {
            return "A feira so apresenta despesas.";
        }
        if (numeroReceitas == numeroMovimentos) {
            return "A feira so apresenta receitas.";
        }
        return interpretarSaldoMisto(saldo, numeroMovimentos > LIMITE_ATIVIDADE_DIVERSIFICADA);
    }

    private String interpretarSaldoMisto(BigDecimal saldo, boolean atividadeDiversificada) {
        int sinal = saldo.signum();
        if (sinal == 0) {
            return "Receitas e despesas equilibradas.";
        }
        String base = sinal > 0 ? "Saldo positivo" : "Saldo negativo";
        return atividadeDiversificada ? base + " com atividade diversificada." : base + ".";
    }

    private String moeda(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP)
                .toPlainString().replace('.', ',') + " EUR";
    }
}
