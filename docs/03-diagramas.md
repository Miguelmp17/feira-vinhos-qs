# Diagramas

Além dos diagramas de casos de uso (ver `02-atores-e-casos-de-uso.md`), a solução é documentada com um diagrama de classes, um diagrama de sequência, o fluxo do menu e o fluxo do pipeline. Todos estão em Mermaid.

## Diagrama de classes

```mermaid
classDiagram
    class AplicacaoFeiraVinhos {
        -Scanner scanner
        -boolean simulacaoExecutada
        +main(args) void
        +executar() void
    }
    class GestorFinanceiro {
        +registarMovimento(descricao, tipo, categoria, valor, data) void
        +listarTodos() List
        +filtrarPorTipo(tipo) List
        +filtrarPorTipoECategoria(tipo, categoria) List
        +pesquisarDescricao(termo) List
    }
    class FeiraVinhos {
        -String nome
        +getNome() String
        +adicionarMovimento(movimento) void
        +getMovimentos() List
    }
    class MovimentoFinanceiro {
        -String descricao
        -BigDecimal valor
        -LocalDate data
        +getDescricao() String
        +getTipo() TipoMovimento
        +getCategoria() CategoriaMovimento
        +getValor() BigDecimal
        +getData() LocalDate
    }
    class CalculadoraResultados {
        +totalPorTipo(movimentos, tipo) BigDecimal
        +calcularSaldo(movimentos) BigDecimal
        +percentagemDespesas(movimentos) BigDecimal
    }
    class RelatorioFinanceiro {
        +gerarResumo(movimentos) String
        +gerarLista(movimentos) String
        +interpretarSaldo(saldo, numeroMovimentos, numeroReceitas) String
    }
    class TipoMovimento {
        <<enumeration>>
        RECEITA
        DESPESA
    }
    class CategoriaMovimento {
        <<enumeration>>
        BILHETES
        ESPACOS
        PATROCINIOS
        INSTALACOES
        SEGURANCA
        LIMPEZA
        LOGISTICA
        +getTipoEsperado() TipoMovimento
    }

    AplicacaoFeiraVinhos --> GestorFinanceiro : usa
    AplicacaoFeiraVinhos --> RelatorioFinanceiro : usa
    AplicacaoFeiraVinhos --> CalculadoraResultados : usa
    GestorFinanceiro --> FeiraVinhos : gere
    FeiraVinhos "1" o-- "0..*" MovimentoFinanceiro : movimentos
    RelatorioFinanceiro --> CalculadoraResultados : usa
    MovimentoFinanceiro --> TipoMovimento
    MovimentoFinanceiro --> CategoriaMovimento
    CategoriaMovimento --> TipoMovimento : tipo esperado
```

A aplicação de consola só fala com o gestor (registo e consulta), com o relatório (texto apresentado) e com a calculadora (indicadores). O gestor é o único que altera a feira, e os movimentos são imutáveis.

## Diagrama de sequência: registar uma receita (UC01)

```mermaid
sequenceDiagram
    actor U as Utilizador
    participant A as AplicacaoFeiraVinhos
    participant G as GestorFinanceiro
    participant M as MovimentoFinanceiro
    participant F as FeiraVinhos
    U->>A: opção 1 (registar receita)
    A->>U: pede descrição, categoria e valor
    U->>A: descrição, categoria e valor
    A->>G: registarMovimento(descricao, tipo, categoria, valor, data)
    G->>M: cria o movimento e valida os dados
    alt dados inválidos
        M-->>A: IllegalArgumentException
        A->>U: Não foi possível concluir a operação
    else dados válidos
        G->>F: adicionarMovimento(movimento)
        A->>U: Movimento registado com sucesso
    end
```

## Fluxo do menu da aplicação

```mermaid
flowchart TD
    I([Início]) --> M[Mostrar resumo e menu]
    M --> E{Há entrada?}
    E -- não --> Z([Fim])
    E -- sim --> O{Opção escolhida}
    O -- 0 --> S[Despedir-se] --> Z
    O -- 1 ou 2 --> R[Registar receita ou despesa] --> M
    O -- 3 --> L[Listar movimentos] --> M
    O -- 4 --> F[Filtrar por tipo] --> M
    O -- 5 --> N[Consultar indicadores] --> M
    O -- 6 --> P[Executar simulação] --> M
    O -- outra --> D[Opção não reconhecida] --> M
```

Qualquer erro de validação nas opções 1 a 6 mostra uma mensagem e volta a "Mostrar resumo e menu".

## Fluxo do pipeline de integração contínua

```mermaid
flowchart TD
    A["Push, pull request ou execução manual"] --> B["Obter código e preparar Java 17"]
    B --> C["mvn -Pgithub clean verify"]
    C --> D{"Todos os testes passam?"}
    D -- não --> X(["Pipeline falha"])
    D -- sim --> E{"Cobertura de linhas ≥ 50%?"}
    E -- não --> X
    E -- sim --> F{"Checkstyle sem violações?"}
    F -- não --> X
    F -- sim --> G{"PMD sem violações?"}
    G -- não --> X
    G -- sim --> H(["Pipeline com sucesso"])
```
