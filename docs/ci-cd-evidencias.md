# Evidências do pipeline CI/CD

## Repositório GitHub

https://github.com/Miguelmp17/feira-vinhos-qs

## Controlos de qualidade do pipeline

O pipeline está definido em `.github/workflows/ci.yml` e corre, em cada `push`, `pull_request` ou execução manual, o comando:

```
mvn --batch-mode -Pgithub clean verify
```

O perfil Maven `github` aplica os seguintes controlos, e a execução termina com falha se algum não for cumprido:

| Controlo | Ferramenta | Critério | Falha o pipeline quando |
|----------|------------|----------|-------------------------|
| Testes unitários | JUnit 5 / Surefire | Todos os testes passam | Algum teste falha |
| Cobertura de código | JaCoCo (`check`) | Cobertura global de linhas ≥ 50% | A cobertura é inferior a 50% |
| Análise estática de estilo | Checkstyle (`check`) | Zero violações das regras de `config/checkstyle.xml` | Existe pelo menos uma violação |
| Análise estática de código | PMD (`check`) | Zero violações das regras de `config/pmd-ruleset.xml` | Existe pelo menos uma violação |

As regras de Checkstyle e de PMD foram alargadas pelo grupo (ver `docs/analise-estatica-inventario-problemas.md`).

## Execução bem-sucedida

![Execução bem-sucedida do pipeline no GitHub Actions](ci-cd-pipeline-sucesso.png)

[Indicar aqui o nome da execução e o commit, visíveis na captura. A imagem deve estar em `docs/ci-cd-pipeline-sucesso.png` e mostrar o nome do workflow e o resultado "Success".]
