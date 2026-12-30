package pt.feiravinhos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Regista e consulta os movimentos financeiros de uma feira.
 */
public class GestorFinanceiro {
    private final FeiraVinhos feira;

    /**
     * Cria um gestor para a feira indicada.
     *
     * @param feira feira a gerir
     * @throws NullPointerException se a feira for nula
     */
    public GestorFinanceiro(FeiraVinhos feira) {
        this.feira = Objects.requireNonNull(feira, "A feira e obrigatoria.");
    }

    /**
     * Cria e regista um novo movimento. A validação dos dados é feita pelo
     * construtor de {@link MovimentoFinanceiro}.
     *
     * @param descricao descrição do movimento
     * @param tipo tipo do movimento
     * @param categoria categoria, que tem de corresponder ao tipo
     * @param valor valor positivo
     * @param data data do movimento
     * @throws IllegalArgumentException se algum dado for inválido
     * @throws NullPointerException se o tipo, a categoria, o valor ou a data forem nulos
     */
    public void registarMovimento(String descricao, TipoMovimento tipo,
                                 CategoriaMovimento categoria, BigDecimal valor, LocalDate data) {
        feira.adicionarMovimento(new MovimentoFinanceiro(descricao, tipo, categoria, valor, data));
    }

    /**
     * Lista todos os movimentos registados.
     *
     * @return uma cópia da lista de movimentos
     */
    public List<MovimentoFinanceiro> listarTodos() {
        return new ArrayList<>(feira.getMovimentos());
    }

    /**
     * Lista os movimentos de um tipo.
     *
     * @param tipo tipo pretendido
     * @return movimentos desse tipo
     * @throws NullPointerException se o tipo for nulo
     */
    public List<MovimentoFinanceiro> filtrarPorTipo(TipoMovimento tipo) {
        Objects.requireNonNull(tipo, "O tipo e obrigatorio.");
        return filtrar(movimento -> movimento.getTipo() == tipo);
    }

    /**
     * Lista os movimentos de um tipo e de uma categoria.
     *
     * @param tipo tipo pretendido
     * @param categoria categoria pretendida
     * @return movimentos que cumprem os dois critérios
     * @throws NullPointerException se o tipo ou a categoria forem nulos
     */
    public List<MovimentoFinanceiro> filtrarPorTipoECategoria(
            TipoMovimento tipo, CategoriaMovimento categoria) {
        Objects.requireNonNull(tipo, "O tipo e obrigatorio.");
        Objects.requireNonNull(categoria, "A categoria e obrigatoria.");
        return filtrar(movimento -> movimento.getTipo() == tipo
                && movimento.getCategoria() == categoria);
    }

    /**
     * Pesquisa movimentos cuja descrição contenha o termo, ignorando maiúsculas e
     * espaços nas pontas do termo.
     *
     * @param termo texto a procurar
     * @return movimentos encontrados
     * @throws IllegalArgumentException se o termo for nulo
     */
    public List<MovimentoFinanceiro> pesquisarDescricao(String termo) {
        if (termo == null) {
            throw new IllegalArgumentException("O termo e obrigatorio.");
        }
        String termoNormalizado = termo.trim().toLowerCase(Locale.ROOT);
        return filtrar(movimento -> movimento.getDescricao()
                .toLowerCase(Locale.ROOT).contains(termoNormalizado));
    }

    private List<MovimentoFinanceiro> filtrar(Predicate<MovimentoFinanceiro> criterio) {
        return feira.getMovimentos().stream()
                .filter(criterio)
                .collect(Collectors.toList());
    }
}
