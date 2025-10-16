package br.com.projetoformula;
import java.util.*;

public class TreeUtils {

    public static TreeNode buildTree(List<br.com.projetoformula.ItemFormula> itens) {
        Map<String, TreeNode> nodes = new HashMap<>();
        TreeNode root = null;

        // Cria todos os nós
        for (br.com.projetoformula.ItemFormula item : itens) {
            nodes.put(item.getNome(), new TreeNode() {
                @Override
                public TreeNode getChildAt(int childIndex) {
                    return null;
                }

                @Override
                public int getChildCount() {
                    return 0;
                }

                @Override
                public TreeNode getParent() {
                    return null;
                }

                @Override
                public int getIndex(TreeNode node) {
                    return 0;
                }

                @Override
                public boolean getAllowsChildren() {
                    return false;
                }

                @Override
                public boolean isLeaf() {
                    return false;
                }

                @Override
                public Enumeration<? extends TreeNode> children() {
                    return null;
                }
            });
        }

        // Liga os filhos aos pais
        for (br.com.projetoformula.ItemFormula item : itens) {
            if (item.getComponentePai() == null) {
                root = nodes.get(item.getNome());
            } else {
                TreeNode parent = nodes.get(item.getComponentePai());
                parent.addChild(nodes.get(item.getNome()));
            }
        }

        return root;
    }

    public static void printTree(TreeNode node, int level) {
        for (int i = 0; i < level; i++) System.out.print("  ");
        System.out.println("- " + node.getValue());
        for (TreeNode child : node.getChildren()) {
            printTree(child, level + 1);
        }
    }

    public static double calcularTotal(TreeNode node, List<br.com.projetoformula.ItemFormula> itens) {
        double total = 0;
        for (br.com.projetoformula.ItemFormula item : itens) {
            if (item.getNome().equals(node.getValue())) {
                total += item.getValorUnitario() * item.getQuantidade();
            }
        }
        for (TreeNode child : node.getChildren()) {
            total += calcularTotal(child, itens);
        }
        return total;
    }
}
