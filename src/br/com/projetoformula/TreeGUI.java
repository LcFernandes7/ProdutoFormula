package br.com.projetoformula;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeNode;
import java.awt.*;
import java.util.Arrays;
import java.util.List;

public class TreeGUI extends JFrame {

    public TreeGUI(ProdutoNode root) {
        setTitle("Explosão de Produto");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Converte ProdutoNode → DefaultMutableTreeNode
        DefaultMutableTreeNode swingRoot = createSwingTree(root);
        JTree tree = new JTree(swingRoot);

        add(new JScrollPane(tree), BorderLayout.CENTER);
    }


    private DefaultMutableTreeNode createSwingTree(ProdutoNode node) {
        DefaultMutableTreeNode swingNode = new DefaultMutableTreeNode(node.getItem().getNome());

        for (ProdutoNode child : node.getFilhos()) {
            swingNode.add(createSwingTree(child));
        }

        return swingNode;
    }

}

