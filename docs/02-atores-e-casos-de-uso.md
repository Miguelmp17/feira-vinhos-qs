# Atores e casos de uso

## Atores

| Ator | Tipo | Descrição |
|------|------|-----------|
| Utilizador | Principal | Pessoa que gere as finanças da feira (por exemplo, o tesoureiro). Interage com a aplicação pelo menu de consola. |
| GitHub Actions | Secundário (processo) | Executa o pipeline que compila, testa e verifica a qualidade do código. Não usa a aplicação; ver `docs/ci-cd-evidencias.md`. |

## Casos de uso

| ID | Caso de uso | Requisitos |
|----|-------------|------------|
| UC01 | Registar receita | RF01, RF03, RF12 |
| UC02 | Registar despesa | RF02, RF03, RF12 |
| UC03 | Listar movimentos | RF04 |
| UC04 | Filtrar movimentos por tipo | RF05, RF12 |
| UC05 | Consultar indicadores financeiros | RF06, RF07 |
| UC06 | Executar simulação de utilização | RF08 |
| UC07 | Sair da aplicação | RF13 |
| UC08 | Validar movimento *(incluído em UC01 e UC02)* | RF03 |

O resumo financeiro (RF06) é apresentado automaticamente no topo do menu, antes de cada opção, e não corresponde a um caso de uso iniciado pelo utilizador.

## Diagrama de casos de uso

O Mermaid não tem um diagrama de casos de uso próprio, por isso é representado com um fluxograma: o ator à esquerda e os casos de uso (elipses) dentro da fronteira do sistema.

```mermaid
flowchart LR
    U([Utilizador])
    subgraph SIS["Aplicação Feira de Vinhos"]
        UC1((UC01 Registar receita))
        UC2((UC02 Registar despesa))
        UC3((UC03 Listar movimentos))
        UC4((UC04 Filtrar por tipo))
        UC5((UC05 Consultar indicadores))
        UC6((UC06 Executar simulação))
        UC7((UC07 Sair))
        UC8((UC08 Validar movimento))
    end
    U --- UC1
    U --- UC2
    U --- UC3
    U --- UC4
    U --- UC5
    U --- UC6
    U --- UC7
    UC1 -. include .-> UC8
    UC2 -. include .-> UC8
    UC6 -. include .-> UC8
    UC6 -. include .-> UC3
    UC6 -. include .-> UC5
```

## Descrição dos casos de uso

### UC01 e UC02 — Registar receita / despesa

| Campo | Descrição |
|-------|-----------|
| Ator | Utilizador |
| Pré-condição | A aplicação está em execução e o menu é apresentado. |
| Fluxo principal | 1. O utilizador escolhe a opção 1 (receita) ou 2 (despesa). 2. O sistema pede a descrição. 3. O sistema apresenta as categorias do tipo escolhido e pede a categoria. 4. O sistema pede o valor. 5. O sistema valida os dados (UC08), regista o movimento com a data de hoje e confirma. |
| Fluxos alternativos | A categoria não existe, não corresponde ao tipo, o valor não é numérico ou não é positivo, ou a descrição está vazia: o sistema mostra "Não foi possível concluir a operação" com o motivo e volta ao menu, sem registar nada. |
| Pós-condição | O movimento fica registado e o resumo do menu passa a incluí-lo. |

### UC03 — Listar movimentos

| Campo | Descrição |
|-------|-----------|
| Ator | Utilizador |
| Fluxo principal | O utilizador escolhe a opção 3. O sistema apresenta a lista numerada de movimentos entre dois separadores. |
| Fluxo alternativo | Sem movimentos, o sistema indica que ainda não existem movimentos registados. |

### UC04 — Filtrar movimentos por tipo

| Campo | Descrição |
|-------|-----------|
| Ator | Utilizador |
| Fluxo principal | O utilizador escolhe a opção 4 e indica RECEITA ou DESPESA. O sistema lista só os movimentos desse tipo. |
| Fluxo alternativo | Tipo inválido: o sistema mostra a mensagem de erro e volta ao menu. |

### UC05 — Consultar indicadores financeiros

| Campo | Descrição |
|-------|-----------|
| Ator | Utilizador |
| Fluxo principal | O utilizador escolhe a opção 5. O sistema apresenta receitas, despesas, saldo e a percentagem de despesas face às receitas. |
| Fluxos alternativos | Sem movimentos, a percentagem é 0.00%. Com despesas mas sem receitas, o sistema indica que a percentagem está indisponível. |

### UC06 — Executar simulação de utilização

| Campo | Descrição |
|-------|-----------|
| Ator | Utilizador |
| Fluxo principal | O utilizador escolhe a opção 6. O sistema regista quatro movimentos de exemplo (UC08), lista os movimentos (UC03) e apresenta os indicadores (UC05). |
| Fluxo alternativo | Se a simulação já foi executada, o sistema avisa que não duplica movimentos e apresenta a lista e os indicadores atuais. |

### UC07 — Sair da aplicação

O utilizador escolhe a opção 0 e o sistema despede-se e termina. A aplicação termina também quando a entrada de dados acaba.

### UC08 — Validar movimento

Caso de uso interno, incluído nos registos. Rejeita o movimento se a descrição for nula ou vazia, se a categoria não corresponder ao tipo, se o valor não for positivo ou se faltar o tipo, a categoria, o valor ou a data.
