package pt.feiravinhos;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AplicacaoFeiraVinhosTest {
    private static String executar(String entrada) {
        ByteArrayOutputStream saida = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try {
            System.setOut(new PrintStream(saida, true, StandardCharsets.UTF_8));
            new AplicacaoFeiraVinhos(new Scanner(entrada)).executar();
        } finally {
            System.setOut(original);
        }
        return saida.toString(StandardCharsets.UTF_8);
    }

    @Test
    void sairApresentaDespedidaEResumoVazio() {
        String saida = executar("0\n");
        assertTrue(saida.contains("Até breve!"));
        assertTrue(saida.contains("Receitas: 0,00 EUR"));
    }

    @Test
    void terminaQuandoAEntradaAcaba() {
        String saida = executar("");
        assertTrue(saida.contains("1. Registar receita"));
        assertFalse(saida.contains("Até breve!"));
    }

    @Test
    void opcaoDesconhecidaEIndicada() {
        assertTrue(executar("x\n0\n").contains("Opção não reconhecida."));
    }

    @Test
    void simulacaoInsereQuatroMovimentosEMostraIndicadores() {
        String saida = executar("6\n0\n");
        assertTrue(saida.contains("Foram inseridos quatro movimentos de exemplo."));
        assertTrue(saida.contains("Receitas: 850,00 EUR"));
        assertTrue(saida.contains("Despesas: 300,00 EUR"));
        assertTrue(saida.contains("Saldo: 550,00 EUR"));
        assertTrue(saida.contains("Percentagem de despesas face às receitas: 35.29%"));
    }

    @Test
    void simulacaoRepetidaNaoDuplicaMovimentos() {
        String saida = executar("6\n6\n0\n");
        assertTrue(saida.contains("A simulação já foi executada."));
        assertEquals(1, contar(saida, "Foram inseridos quatro movimentos de exemplo."));
        assertFalse(saida.contains("Receitas: 1700,00 EUR"));
    }

    @Test
    void registarReceitaAtualizaOResumo() {
        String saida = executar("1\nVenda\nbilhetes\n25,50\n0\n");
        assertTrue(saida.contains("Movimento registado com sucesso."));
        assertTrue(saida.contains("Receitas: 25,50 EUR"));
    }

    @Test
    void registarDespesaAtualizaOResumo() {
        String saida = executar("2\nLimpeza geral\nlimpeza\n10\n0\n");
        assertTrue(saida.contains("Movimento registado com sucesso."));
        assertTrue(saida.contains("Despesas: 10,00 EUR"));
    }

    @Test
    void registarComCategoriaDeOutroTipoMostraErro() {
        String saida = executar("1\nX\nlimpeza\n10\n0\n");
        assertTrue(saida.contains(
                "Não foi possível concluir a operação: A categoria nao corresponde ao tipo."));
    }

    @Test
    void registarComCategoriaInexistenteMostraErro() {
        assertTrue(executar("1\nX\nabc\n0\n").contains("Não foi possível concluir a operação"));
    }

    @Test
    void registarComValorInvalidoMostraErro() {
        assertTrue(executar("1\nX\nbilhetes\nabc\n0\n")
                .contains("Não foi possível concluir a operação"));
    }

    @Test
    void listarMostraTodosOsMovimentos() {
        String saida = executar("6\n3\n0\n");
        assertTrue(saida.contains("| RECEITA | BILHETES | Venda de bilhetes (exemplo) | 350,00 EUR"));
        assertTrue(saida.contains("| DESPESA | LIMPEZA |"));
    }

    @Test
    void filtrarPorTipoMostraSoOsMovimentosDesseTipo() {
        String saida = executar("1\nR\nbilhetes\n10\n2\nD\nlimpeza\n5\n4\ndespesa\n0\n");
        assertTrue(saida.contains("| DESPESA | LIMPEZA | D | 5,00 EUR"));
        assertFalse(saida.contains("| RECEITA |"));
    }

    @Test
    void filtrarComTipoInvalidoMostraErro() {
        assertTrue(executar("4\nabc\n0\n").contains("Não foi possível concluir a operação"));
    }

    @Test
    void indicadoresSemMovimentosMostramZero() {
        assertTrue(executar("5\n0\n")
                .contains("Percentagem de despesas face às receitas: 0.00%"));
    }

    @Test
    void indicadoresComDespesasSemReceitasMostramIndisponivel() {
        String saida = executar("2\nD\nlimpeza\n10\n5\n0\n");
        assertTrue(saida.contains("Percentagem indisponível:"));
    }

    @Test
    void construtorRejeitaScannerNulo() {
        assertThrows(NullPointerException.class, () -> new AplicacaoFeiraVinhos(null));
    }

    @Test
    void mainLeDaEntradaPadrao() {
        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        ByteArrayOutputStream saida = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream("0\n".getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(saida, true, StandardCharsets.UTF_8));
            AplicacaoFeiraVinhos.main(new String[0]);
        } finally {
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
        assertTrue(saida.toString(StandardCharsets.UTF_8).contains("Até breve!"));
    }

    private static int contar(String texto, String procurado) {
        int total = 0;
        int posicao = texto.indexOf(procurado);
        while (posicao >= 0) {
            total++;
            posicao = texto.indexOf(procurado, posicao + procurado.length());
        }
        return total;
    }
}
