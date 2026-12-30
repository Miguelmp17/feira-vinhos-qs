package pt.feiravinhos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

/**
 * Aplicação de consola para registar e consultar os movimentos financeiros da feira.
 */
public class AplicacaoFeiraVinhos {
    private final Scanner scanner;
    private final GestorFinanceiro gestor;
    private final RelatorioFinanceiro relatorio;
    private final CalculadoraResultados calculadora;
    private boolean simulacaoExecutada;

    /**
     * Cria a aplicação a ler as opções do scanner indicado.
     *
     * @param scanner origem das opções do utilizador
     * @throws NullPointerException se o scanner for nulo
     */
    public AplicacaoFeiraVinhos(Scanner scanner) {
        this.scanner = Objects.requireNonNull(scanner, "Scanner obrigatorio.");
        FeiraVinhos feira = new FeiraVinhos("Feira de Vinhos");
        this.gestor = new GestorFinanceiro(feira);
        this.calculadora = new CalculadoraResultados();
        this.relatorio = new RelatorioFinanceiro(calculadora);
    }

    /**
     * Ponto de entrada da aplicação.
     *
     * @param args argumentos da linha de comandos (não utilizados)
     */
    public static void main(String[] args) {
        new AplicacaoFeiraVinhos(new Scanner(System.in)).executar();
    }

    /**
     * Apresenta o menu e processa opções até o utilizador sair ou a entrada terminar.
     */
    public void executar() {
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            if (!scanner.hasNextLine()) {
                break;
            }
            continuar = processarOpcao(scanner.nextLine().trim());
        }
    }

    private void mostrarMenu() {
        System.out.println("\n============================================");
        System.out.print(relatorio.gerarResumo(gestor.listarTodos()));
        System.out.println("============================================");
        System.out.println("1. Registar receita");
        System.out.println("2. Registar despesa");
        System.out.println("3. Listar todos os movimentos");
        System.out.println("4. Filtrar movimentos por tipo");
        System.out.println("5. Consultar indicadores financeiros");
        System.out.println("6. Simulação de Utilização (dados de exemplo)");
        System.out.println("0. Sair");
        System.out.print("Opção: ");
    }

    private boolean processarOpcao(String opcao) {
        if ("0".equals(opcao)) {
            System.out.println("Até breve!");
            return false;
        }
        try {
            executarOpcao(opcao);
        } catch (IllegalArgumentException | IllegalStateException erro) {
            System.out.println("Não foi possível concluir a operação: " + erro.getMessage());
        }
        return true;
    }

    private void executarOpcao(String opcao) {
        switch (opcao) {
            case "1" -> registarPeloMenu(TipoMovimento.RECEITA);
            case "2" -> registarPeloMenu(TipoMovimento.DESPESA);
            case "3" -> System.out.print(relatorio.gerarLista(gestor.listarTodos()));
            case "4" -> filtrarPeloMenu();
            case "5" -> apresentarIndicadores();
            case "6" -> simularUtilizacao();
            default -> System.out.println("Opção não reconhecida.");
        }
    }

    private void registarPeloMenu(TipoMovimento tipo) {
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        System.out.println("Categorias disponíveis para " + tipo + ":");
        for (CategoriaMovimento categoria : CategoriaMovimento.values()) {
            if (categoria.getTipoEsperado() == tipo) {
                System.out.println("- " + categoria);
            }
        }
        System.out.print("Categoria (nome): ");
        CategoriaMovimento categoria = CategoriaMovimento.valueOf(
                scanner.nextLine().trim().toUpperCase(Locale.ROOT));
        System.out.print("Valor (exemplo: 25.50): ");
        BigDecimal valor = new BigDecimal(scanner.nextLine().trim().replace(',', '.'));
        gestor.registarMovimento(descricao, tipo, categoria, valor, LocalDate.now());
        System.out.println("Movimento registado com sucesso.");
    }

    private void filtrarPeloMenu() {
        System.out.print("Tipo (RECEITA ou DESPESA): ");
        TipoMovimento tipo = TipoMovimento.valueOf(
                scanner.nextLine().trim().toUpperCase(Locale.ROOT));
        System.out.print(relatorio.gerarLista(gestor.filtrarPorTipo(tipo)));
    }

    private void apresentarIndicadores() {
        List<MovimentoFinanceiro> movimentos = gestor.listarTodos();
        System.out.print(relatorio.gerarResumo(movimentos));
        try {
            System.out.println("Percentagem de despesas face às receitas: "
                    + calculadora.percentagemDespesas(movimentos).toPlainString() + "%");
        } catch (IllegalStateException erro) {
            System.out.println("Percentagem indisponível: " + erro.getMessage());
        }
    }

    private void simularUtilizacao() {
        if (simulacaoExecutada) {
            System.out.println("A simulação já foi executada. Não foram duplicados movimentos.");
        } else {
            registarMovimentosExemplo();
            simulacaoExecutada = true;
            System.out.println("\nForam inseridos quatro movimentos de exemplo.");
            System.out.println("Esta função permite experimentar a aplicação sem introdução manual de dados.");
        }
        System.out.print(relatorio.gerarLista(gestor.listarTodos()));
        apresentarIndicadores();
    }

    private void registarMovimentosExemplo() {
        LocalDate hoje = LocalDate.now();
        gestor.registarMovimento("Venda de bilhetes (exemplo)", TipoMovimento.RECEITA,
                CategoriaMovimento.BILHETES, new BigDecimal("350.00"), hoje);
        gestor.registarMovimento("Aluguer de espaços (exemplo)", TipoMovimento.RECEITA,
                CategoriaMovimento.ESPACOS, new BigDecimal("500.00"), hoje);
        gestor.registarMovimento("Serviços de segurança (exemplo)", TipoMovimento.DESPESA,
                CategoriaMovimento.SEGURANCA, new BigDecimal("200.00"), hoje);
        gestor.registarMovimento("Serviços de limpeza (exemplo)", TipoMovimento.DESPESA,
                CategoriaMovimento.LIMPEZA, new BigDecimal("100.00"), hoje);
    }
}
