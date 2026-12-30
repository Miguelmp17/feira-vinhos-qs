# Plano de testes

## Objetivo e âmbito

Verificar que a aplicação Feira de Vinhos cumpre os requisitos de `01-requisitos.md` e que o código mantém os critérios de qualidade exigidos. O âmbito é todo o código de produção em `src/main/java/pt/feiravinhos/` (8 classes).

## Estratégia

| Nível | O que testa | Como |
|-------|-------------|------|
| Unitário | Cada classe isoladamente: `MovimentoFinanceiro`, `FeiraVinhos`, `GestorFinanceiro`, `CalculadoraResultados`, `RelatorioFinanceiro` | Uma classe de teste por classe, com JUnit 5 |
| Integração (consola) | A aplicação completa, ligando menu, gestor, calculadora e relatório | `AplicacaoFeiraVinhosTest` simula as opções do utilizador com um `Scanner` sobre texto e captura o que a aplicação escreve na consola |
| Qualidade estática | Estilo, nomes, complexidade, código morto | Checkstyle e PMD, executados no mesmo comando que os testes |
| Aceitação automática | Critérios de qualidade no pipeline | GitHub Actions executa `mvn -Pgithub clean verify` em cada alteração |

### Técnicas de desenho dos testes

- **Partições de equivalência**: dados válidos e inválidos para descrição, categoria, tipo, valor e data.
- **Valores-limite**: valor zero, valor negativo e valor positivo; lista de movimentos vazia, com um e com vários; percentagem sem receitas.
- **Valores nulos**: todos os métodos públicos com argumentos obrigatórios são testados com `null`.
- **Cada ramo de decisão**: `interpretarSaldo` tem um teste por ramo (sem movimentos, só despesas, só receitas, saldo positivo, negativo e equilibrado, com e sem atividade diversificada).
- **Adivinhação de erros**: opções desconhecidas, categoria inexistente ou de outro tipo, valor não numérico, simulação repetida, entrada que termina sem opção de saída.

## Ferramentas

| Ferramenta | Versão | Função |
|------------|--------|--------|
| JUnit Jupiter | 5.13.4 | Escrita e execução dos testes |
| Maven Surefire | 3.6.0 | Execução dos testes no Maven |
| JaCoCo | 0.8.15 | Medição e verificação da cobertura de linhas |
| Checkstyle (plugin 3.6.0, motor 10.26.1) | — | Análise estática de estilo, com `config/checkstyle.xml` |
| PMD (plugin 3.28.0) | — | Análise estática de código, com `config/pmd-ruleset.xml` |
| GitHub Actions | — | Pipeline de integração contínua (`.github/workflows/ci.yml`) |

## Ambiente de teste

- Local: Windows, JDK 21 e Maven 3.10.3, com compilação em `--release 17`.
- Pipeline: Ubuntu (`ubuntu-latest`), Temurin JDK 17 e Maven.
- Dados de teste: criados em memória em cada teste, sem ficheiros nem bases de dados.

## Critérios de aceitação

| Critério | Limite | Como é verificado | Resultado (v02) |
|----------|--------|-------------------|-----------------|
| Testes unitários | Todos passam | Surefire | 63 testes, 0 falhas |
| Cobertura global de linhas | ≥ 50% | JaCoCo `check` | 100% (216 de 216 linhas) |
| Violações do Checkstyle | 0 | Checkstyle `check` | 0 |
| Violações do PMD | 0 | PMD `check` | 0 |
| Pipeline | Termina com sucesso | GitHub Actions | Sucesso (ver `ci-cd-evidencias.md`) |

O pipeline termina com falha se algum destes critérios não for cumprido.

## Critérios de entrada e de saída

- **Entrada**: o código compila e o projeto está num repositório GitHub com o pipeline configurado.
- **Saída**: todos os critérios de aceitação cumpridos e o pipeline com sucesso no último commit.

## Resultados

| Métrica | v01 (original) | v02 (refatorada) |
|---------|----------------|------------------|
| Testes unitários | 3 | 63 |
| Cobertura de instruções | — | 100% (935 de 935) |
| Cobertura de linhas | 22% | 100% (216 de 216) |
| Cobertura de ramos | — | 97% (69 de 71) |
| Métodos cobertos | — | 46 de 46 |
| Violações Checkstyle (regras de partida) | 2 | 0 (com regras alargadas) |
| Pipeline | Falha (cobertura abaixo de 50%) | Sucesso |

Os valores da v02 vêm do relatório JaCoCo (`target/site/jacoco/index.html`) e da execução de `mvn -Pgithub clean verify`.

## Riscos e limitações

- A cobertura de linhas de 100% não garante a ausência de erros: dois ramos de decisão (de 71) não são cobertos.
- A aplicação lê a entrada com `Scanner`; os testes cobrem entradas completas e o fim da entrada no menu, mas não uma entrada que termine a meio de um registo.
- Os testes da aplicação comparam o texto escrito na consola, por isso alterar as mensagens exige atualizar os testes.
- As funcionalidades RF09 a RF11 só têm testes unitários, porque o menu não as expõe.
