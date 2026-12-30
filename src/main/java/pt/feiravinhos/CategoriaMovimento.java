package pt.feiravinhos;

/**
 * Categorias possíveis de um movimento, cada uma associada ao tipo de movimento esperado.
 */
public enum CategoriaMovimento {
    /** Venda de bilhetes. */
    BILHETES(TipoMovimento.RECEITA),
    /** Aluguer de espaços. */
    ESPACOS(TipoMovimento.RECEITA),
    /** Patrocínios recebidos. */
    PATROCINIOS(TipoMovimento.RECEITA),
    /** Despesas com instalações. */
    INSTALACOES(TipoMovimento.DESPESA),
    /** Despesas com segurança. */
    SEGURANCA(TipoMovimento.DESPESA),
    /** Despesas com limpeza. */
    LIMPEZA(TipoMovimento.DESPESA),
    /** Despesas com logística. */
    LOGISTICA(TipoMovimento.DESPESA);

    private final TipoMovimento tipo;

    CategoriaMovimento(TipoMovimento tipo) {
        this.tipo = tipo;
    }

    /**
     * Indica o tipo de movimento a que esta categoria pertence.
     *
     * @return o tipo esperado (receita ou despesa)
     */
    public TipoMovimento getTipoEsperado() {
        return tipo;
    }
}
