# Requisitos

Os requisitos abaixo são os que teriam dado origem ao projeto. Foram reconstruídos a partir do comportamento esperado da aplicação (README do projeto e código).

## Requisitos funcionais

| ID | Requisito | Prioridade |
|----|-----------|------------|
| RF01 | O utilizador pode registar uma **receita**, indicando descrição, categoria e valor. A data é a do dia. | Alta |
| RF02 | O utilizador pode registar uma **despesa**, indicando descrição, categoria e valor. A data é a do dia. | Alta |
| RF03 | O sistema valida cada movimento: a descrição é obrigatória, o valor tem de ser positivo e a categoria tem de corresponder ao tipo (receita ou despesa). | Alta |
| RF04 | O utilizador pode listar todos os movimentos, numerados, com data, tipo, categoria, descrição e valor. | Alta |
| RF05 | O utilizador pode filtrar os movimentos por tipo (receita ou despesa). | Média |
| RF06 | O sistema apresenta, no topo do menu, o resumo financeiro (receitas, despesas e saldo), que reflete sempre os movimentos existentes. Os valores são apresentados em euros, com duas casas decimais. | Alta |
| RF07 | O utilizador pode consultar a percentagem de despesas face às receitas, com duas casas decimais. Sem receitas e com despesas, a percentagem é indicada como indisponível. | Média |
| RF08 | O utilizador pode executar uma simulação que regista quatro movimentos de exemplo (receitas de 850,00 EUR e despesas de 300,00 EUR). Repetir a simulação não duplica os movimentos. | Média |
| RF09 | O sistema permite pesquisar movimentos pela descrição, sem distinguir maiúsculas de minúsculas. *(Disponível na camada de serviço; sem opção no menu.)* | Baixa |
| RF10 | O sistema permite filtrar movimentos por tipo e categoria em simultâneo. *(Disponível na camada de serviço; sem opção no menu.)* | Baixa |
| RF11 | O sistema interpreta o saldo em linguagem corrente (por exemplo, "Saldo positivo" ou "A feira so apresenta despesas"). *(Disponível na camada de relatório; sem opção no menu.)* | Baixa |
| RF12 | Perante dados inválidos (opção desconhecida, categoria inexistente, valor não numérico, categoria de outro tipo), o sistema apresenta uma mensagem de erro e volta ao menu, sem terminar. | Alta |
| RF13 | O utilizador pode sair da aplicação, que também termina quando a entrada acaba. | Média |

## Requisitos não funcionais

| ID | Categoria | Requisito |
|----|-----------|-----------|
| RNF01 | Tecnologia | A aplicação é desenvolvida em Java 17 e construída com Maven. |
| RNF02 | Interface | A aplicação é de consola, com menu numerado. |
| RNF03 | Exatidão | Os valores monetários usam `BigDecimal`, para evitar erros de arredondamento, e são apresentados no formato `0,00 EUR`. |
| RNF04 | Usabilidade | O valor pode ser introduzido com ponto ou vírgula decimal, e a categoria sem distinguir maiúsculas de minúsculas. |
| RNF05 | Robustez | Entradas inválidas nunca terminam a aplicação nem corrompem os dados (ver RF12). |
| RNF06 | Manutenibilidade | Cada método tem no máximo 30 linhas e complexidade ciclomática até 10. |
| RNF07 | Encapsulamento | O estado interno é privado; os movimentos são imutáveis e a lista da feira só pode ser lida. |
| RNF08 | Qualidade (testes) | A cobertura global de linhas, medida pelo JaCoCo, é de pelo menos 50%. |
| RNF09 | Qualidade (código) | O código não tem violações das regras de Checkstyle e de PMD configuradas em `config/`. |
| RNF10 | Integração contínua | Cada alteração é verificada automaticamente por um pipeline GitHub Actions, que falha se algum critério de qualidade não for cumprido. |
| RNF11 | Portabilidade | A aplicação e a construção funcionam em qualquer sistema com JDK 17 ou superior. |
| RNF12 | Documentação | As classes, enumerações e métodos públicos têm Javadoc. |
