package br.com.projetoformula;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FormulaService {

    public static ProdutoNode buildTree(List<br.com.projetoformula.ItemFormula> itens) {
        Map<String, ProdutoNode> mapa = new HashMap<>();
        ProdutoNode raiz = null;

        // Cria nós
        for (br.com.projetoformula.ItemFormula item : itens) {
            mapa.put(item.getNome(), new ProdutoNode(item));
        }

        // Liga pais e filhos
        for (br.com.projetoformula.ItemFormula item : itens) {
            ProdutoNode node = mapa.get(item.getNome());
            if (item.getComponentePai() == null) {
                raiz = node;
            } else {
                ProdutoNode pai = mapa.get(item.getComponentePai());
                if (pai != null) {
                    pai.addFilho(node);
                }
            }
        }

        return raiz;
    }

    public static void printTree(ProdutoNode node, int nivel) {
        for (int i = 0; i < nivel; i++) System.out.print("  ");
        System.out.printf("- %s (Qtd: %d, Valor: %.2f)\n",
                node.getItem().getNome(),
                node.getItem().getQuantidade(),
                node.getItem().getValorUnitario());

        for (ProdutoNode filho : node.getFilhos()) {
            printTree(filho, nivel + 1);
        }
    }

    public static double calcularTotal(ProdutoNode node) {
        double total = node.getItem().getValorUnitario() * node.getItem().getQuantidade();
        for (ProdutoNode filho : node.getFilhos()) {
            total += calcularTotal(filho);
        }
        return total;
    }

    public static boolean atualizarPreco(ProdutoNode node, String nomeComponente, double novoValor) {
        if (node.getItem().getNome().equalsIgnoreCase(nomeComponente)) {
            node.getItem().setValorUnitario(novoValor);
            return true;
        }
        for (ProdutoNode filho : node.getFilhos()) {
            if (atualizarPreco(filho, nomeComponente, novoValor)) {
                return true;
            }
        }
        return false;
    }
}
