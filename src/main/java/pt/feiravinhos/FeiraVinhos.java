package pt.feiravinhos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Feira de vinhos, que guarda os movimentos financeiros registados.
 */
public class FeiraVinhos {
    private final String nome;
    private final List<MovimentoFinanceiro> movimentos = new ArrayList<>();

    /**
     * Cria uma feira com o nome indicado.
     *
     * @param nome nome da feira (não pode ser nulo nem vazio)
     * @throws IllegalArgumentException se o nome for nulo ou vazio
     */
    public FeiraVinhos(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da feira e obrigatorio.");
        }
        this.nome = nome.trim();
    }

    /**
     * Devolve o nome da feira.
     *
     * @return o nome, sem espaços nas pontas
     */
    public String getNome() {
        return nome;
    }

    /**
     * Acrescenta um movimento à feira.
     *
     * @param movimento movimento a acrescentar
     * @throws NullPointerException se o movimento for nulo
     */
    public void adicionarMovimento(MovimentoFinanceiro movimento) {
        movimentos.add(Objects.requireNonNull(movimento, "Movimento obrigatorio."));
    }

    /**
     * Devolve uma vista só de leitura dos movimentos registados.
     *
     * @return lista não modificável dos movimentos
     */
    public List<MovimentoFinanceiro> getMovimentos() {
        return Collections.unmodifiableList(movimentos);
    }
}
