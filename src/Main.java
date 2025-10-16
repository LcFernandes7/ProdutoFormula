import br.com.projetoformula.FormulaService;
import br.com.projetoformula.ItemFormula;
import br.com.projetoformula.ProdutoNode;
import br.com.projetoformula.TreeGUI;

import javax.swing.*;
import javax.swing.tree.TreeNode;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Lista de itens da caneta
        List<ItemFormula> itens = Arrays.asList(
                new ItemFormula("Caneta", null, 1, 2.50),
                new ItemFormula("Tinta", "Caneta", 1, 0.80),
                new ItemFormula("Pigmento", "Tinta", 1, 0.30),
                new ItemFormula("Solvente", "Tinta", 1, 0.50),
                new ItemFormula("Corpo", "Caneta", 1, 1.00),
                new ItemFormula("Plástico", "Corpo", 1, 0.70),
                new ItemFormula("Clip", "Corpo", 1, 0.30),
                new ItemFormula("Tampa", "Caneta", 1, 0.70),
                new ItemFormula("Plástico", "Tampa", 1, 0.50),
                new ItemFormula("Vedação", "Tampa", 1, 0.20)
        );

        ProdutoNode raiz = FormulaService.buildTree(itens);
        FormulaService.printTree(raiz, 0);
        double total = FormulaService.calcularTotal(raiz);
        System.out.printf("\nValor total da caneta: R$ %.2f\n", total);

        SwingUtilities.invokeLater(() -> new TreeGUI(raiz).setVisible(true));
    }

}
