# Matriz de rastreabilidade

A matriz liga cada requisito aos casos de uso, aos artefactos de código que o implementam e aos testes que o verificam. Os testes estão em `src/test/java/pt/feiravinhos/`, indicados como `Classe.método`.

## Requisitos funcionais

| Requisito | Caso de uso | Artefactos de código | Testes |
|-----------|-------------|----------------------|--------|
| RF01 Registar receita | UC01 | `AplicacaoFeiraVinhos.registarPeloMenu`, `GestorFinanceiro.registarMovimento` | `AplicacaoFeiraVinhosTest.registarReceitaAtualizaOResumo`, `GestorFinanceiroTest.registarMovimentoGuardaMovimentoValido` |
| RF02 Registar despesa | UC02 | `AplicacaoFeiraVinhos.registarPeloMenu`, `GestorFinanceiro.registarMovimento` | `AplicacaoFeiraVinhosTest.registarDespesaAtualizaOResumo` |
| RF03 Validar movimento | UC08 | `MovimentoFinanceiro` (construtor), `CategoriaMovimento.getTipoEsperado` | `MovimentoFinanceiroTest.criaMovimentoValidoComTodosOsDados`, `removeEspacosNasPontasDaDescricao`, `rejeitaDescricaoNulaOuVazia`, `rejeitaCategoriaQueNaoCorrespondeAoTipo`, `rejeitaValorZeroOuNegativo`, `rejeitaTipoCategoriaValorOuDataNulos`, `categoriasIndicamOTipoEsperado`; `GestorFinanceiroTest.registarMovimentoRejeitaValorNegativo`, `registarMovimentoComTipoNuloLancaExcecao` |
| RF04 Listar movimentos | UC03 | `RelatorioFinanceiro.gerarLista`, `GestorFinanceiro.listarTodos` | `RelatorioFinanceiroTest.gerarListaSemMovimentosIndicaQueEstaVazia`, `gerarListaNumeraOsMovimentosEUsaOMesmoSeparadorNoInicioENoFim`, `gerarListaRejeitaListaNula`; `GestorFinanceiroTest.listarTodosDevolveUmaCopia`; `AplicacaoFeiraVinhosTest.listarMostraTodosOsMovimentos` |
| RF05 Filtrar por tipo | UC04 | `AplicacaoFeiraVinhos.filtrarPeloMenu`, `GestorFinanceiro.filtrarPorTipo` | `GestorFinanceiroTest.filtrarPorTipoDevolveApenasOsMovimentosDesseTipo`, `filtrarPorTipoRejeitaTipoNulo`; `AplicacaoFeiraVinhosTest.filtrarPorTipoMostraSoOsMovimentosDesseTipo`, `filtrarComTipoInvalidoMostraErro` |
| RF06 Resumo financeiro | UC05 | `RelatorioFinanceiro.gerarResumo`, `CalculadoraResultados.totalPorTipo`, `calcularSaldo` | `RelatorioFinanceiroTest.gerarResumoApresentaReceitasDespesasESaldo`, `gerarResumoSemMovimentosApresentaZeros`; `CalculadoraResultadosTest.totalPorTipoSomaApenasAsReceitas`, `totalPorTipoSomaApenasAsDespesas`, `totalPorTipoDeListaVaziaEZero`, `calcularSaldoSubtraiDespesasAsReceitas`, `calcularSaldoPodeSerNegativo`, `rejeitaArgumentosNulos`; `AplicacaoFeiraVinhosTest.sairApresentaDespedidaEResumoVazio` |
| RF07 Percentagem de despesas | UC05 | `CalculadoraResultados.percentagemDespesas`, `AplicacaoFeiraVinhos.apresentarIndicadores` | `CalculadoraResultadosTest.percentagemDespesasArredondaADuasCasasDecimais`, `percentagemDespesasSemMovimentosEZero`, `percentagemDespesasSemReceitasLancaExcecao`; `AplicacaoFeiraVinhosTest.indicadoresSemMovimentosMostramZero`, `indicadoresComDespesasSemReceitasMostramIndisponivel` |
| RF08 Simulação | UC06 | `AplicacaoFeiraVinhos.simularUtilizacao`, `registarMovimentosExemplo` | `AplicacaoFeiraVinhosTest.simulacaoInsereQuatroMovimentosEMostraIndicadores`, `simulacaoRepetidaNaoDuplicaMovimentos` |
| RF09 Pesquisar por descrição | — | `GestorFinanceiro.pesquisarDescricao` | `GestorFinanceiroTest.pesquisarDescricaoIgnoraMaiusculasEEspacosNasPontas`, `pesquisarDescricaoSemResultados`, `pesquisarDescricaoRejeitaTermoNulo` |
| RF10 Filtrar por tipo e categoria | — | `GestorFinanceiro.filtrarPorTipoECategoria` | `GestorFinanceiroTest.filtrarPorTipoECategoriaAplicaOsDoisCriterios`, `filtrarPorTipoECategoriaRejeitaArgumentosNulos` |
| RF11 Interpretar saldo | — | `RelatorioFinanceiro.interpretarSaldo`, `interpretarSaldoMisto` | `RelatorioFinanceiroTest.interpretarSaldoSemMovimentos`, `interpretarSaldoSoComDespesas`, `interpretarSaldoSoComReceitas`, `interpretarSaldoPositivo`, `interpretarSaldoNegativo`, `interpretarSaldoEquilibrado`, `interpretarSaldoRejeitaArgumentosInvalidos` |
| RF12 Erros sem terminar | UC01 a UC04 | `AplicacaoFeiraVinhos.processarOpcao` | `AplicacaoFeiraVinhosTest.opcaoDesconhecidaEIndicada`, `registarComCategoriaDeOutroTipoMostraErro`, `registarComCategoriaInexistenteMostraErro`, `registarComValorInvalidoMostraErro`, `filtrarComTipoInvalidoMostraErro` |
| RF13 Sair | UC07 | `AplicacaoFeiraVinhos.executar`, `main` | `AplicacaoFeiraVinhosTest.sairApresentaDespedidaEResumoVazio`, `terminaQuandoAEntradaAcaba`, `mainLeDaEntradaPadrao` |

## Requisitos não funcionais

| Requisito | Artefacto | Verificação |
|-----------|-----------|-------------|
| RNF01 Java 17 e Maven | `pom.xml` (`maven.compiler.release` = 17) | Compilação no pipeline com Java 17 |
| RNF02 Consola | `AplicacaoFeiraVinhos` | `AplicacaoFeiraVinhosTest` (entrada e saída simuladas) |
| RNF03 Exatidão monetária | `BigDecimal` em `MovimentoFinanceiro`, `CalculadoraResultados`, `RelatorioFinanceiro.moeda` | `RelatorioFinanceiroTest.gerarResumoApresentaReceitasDespesasESaldo` e `gerarListaNumeraOsMovimentosEUsaOMesmoSeparadorNoInicioENoFim` (formato `120,50 EUR`) |
| RNF04 Usabilidade | `AplicacaoFeiraVinhos.registarPeloMenu` | `AplicacaoFeiraVinhosTest.registarReceitaAtualizaOResumo` (valor `25,50` e categoria em minúsculas) |
| RNF05 Robustez | `AplicacaoFeiraVinhos.processarOpcao` | Testes do RF12 |
| RNF06 Manutenibilidade | Todas as classes | Checkstyle `MethodLength` (30) e `CyclomaticComplexity` (10); PMD `CyclomaticComplexity` |
| RNF07 Encapsulamento | `MovimentoFinanceiro` (atributos privados e finais), `FeiraVinhos.getMovimentos` | Checkstyle `VisibilityModifier`; `FeiraVinhosTest.listaDeMovimentosNaoPodeSerAlteradaPorFora` |
| RNF08 Cobertura ≥ 50% | Testes unitários | JaCoCo `check` no pipeline (obtido: 100% das linhas) |
| RNF09 Sem violações de análise estática | `config/checkstyle.xml`, `config/pmd-ruleset.xml` | Checkstyle `check` e PMD `check` no pipeline (obtido: 0 violações) |
| RNF10 Integração contínua | `.github/workflows/ci.yml`, perfil Maven `github` | Execução do pipeline; ver `ci-cd-evidencias.md` |
| RNF11 Portabilidade | `pom.xml` | Construção local em Windows (Java 21) e no pipeline em Ubuntu (Java 17) |
| RNF12 Documentação | Javadoc nas classes e métodos públicos | Checkstyle `MissingJavadocType` (só classes e enumerações) |

## Cobertura da rastreabilidade

Todos os requisitos funcionais e não funcionais têm pelo menos um artefacto e uma verificação associados. Os casos de uso UC01 a UC08 estão ligados a requisitos na tabela de `02-atores-e-casos-de-uso.md`.
