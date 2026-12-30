package pt.feiravinhos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Movimento financeiro (receita ou despesa) da feira. É imutável depois de criado.
 */
public class MovimentoFinanceiro {
    private final String descricao;
    private final TipoMovimento tipo;
    private final CategoriaMovimento categoria;
    private final BigDecimal valor;
    private final LocalDate data;

    /**
     * Cria um movimento, validando todos os dados recebidos.
     *
     * @param descricao descrição do movimento (não pode ser nula nem vazia)
     * @param tipo tipo do movimento
     * @param categoria categoria, que tem de corresponder ao tipo
     * @param valor valor positivo do movimento
     * @param data data do movimento
     * @throws IllegalArgumentException se a descrição for vazia, a categoria não
     *         corresponder ao tipo ou o valor não for positivo
     * @throws NullPointerException se o tipo, a categoria, o valor ou a data forem nulos
     */
    public MovimentoFinanceiro(String descricao, TipoMovimento tipo,
                               CategoriaMovimento categoria, BigDecimal valor, LocalDate data) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descricao e obrigatoria.");
        }
        this.tipo = Objects.requireNonNull(tipo, "O tipo e obrigatorio.");
        this.categoria = Objects.requireNonNull(categoria, "A categoria e obrigatoria.");
        if (categoria.getTipoEsperado() != tipo) {
            throw new IllegalArgumentException("A categoria nao corresponde ao tipo.");
        }
        Objects.requireNonNull(valor, "O valor e obrigatorio.");
        if (valor.signum() <= 0) {
            throw new IllegalArgumentException("O valor tem de ser positivo.");
        }
        this.descricao = descricao.trim();
        this.valor = valor;
        this.data = Objects.requireNonNull(data, "A data e obrigatoria.");
    }

    /**
     * Devolve a descrição do movimento, sem espaços nas pontas.
     *
     * @return a descrição
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Devolve o tipo do movimento.
     *
     * @return o tipo
     */
    public TipoMovimento getTipo() {
        return tipo;
    }

    /**
     * Devolve a categoria do movimento.
     *
     * @return a categoria
     */
    public CategoriaMovimento getCategoria() {
        return categoria;
    }

    /**
     * Devolve o valor do movimento.
     *
     * @return o valor, sempre positivo
     */
    public BigDecimal getValor() {
        return valor;
    }

    /**
     * Devolve a data do movimento.
     *
     * @return a data
     */
    public LocalDate getData() {
        return data;
    }
}
