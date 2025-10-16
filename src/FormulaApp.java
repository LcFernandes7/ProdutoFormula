package br.com.projetoformula;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FormulaApp extends JFrame {
    private JTextArea areaArvore;
    private JTextField txtProduto, txtComponente, txtPai, txtQuantidade, txtValor, txtAtualizarNome, txtAtualizarValor;
    private List<ItemFormula> itens = new ArrayList<>();
    private ProdutoNode raiz;

    public FormulaApp() {
        setTitle("Sistema de Fórmulas de Produto");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Painel superior - Cadastro
        JPanel painelCadastro = new JPanel(new GridLayout(6, 2, 5, 5));
        painelCadastro.setBorder(BorderFactory.createTitledBorder("Cadastrar Item de Fórmula"));

        txtProduto = new JTextField();
        txtComponente = new JTextField();
        txtPai = new JTextField();
        txtQuantidade = new JTextField();
        txtValor = new JTextField();

        painelCadastro.add(new JLabel("Produto (raiz):"));
        painelCadastro.add(txtProduto);
        painelCadastro.add(new JLabel("Componente:"));
        painelCadastro.add(txtComponente);
        painelCadastro.add(new JLabel("Pai do componente (ou vazio se for raiz):"));
        painelCadastro.add(txtPai);
        painelCadastro.add(new JLabel("Quantidade:"));
        painelCadastro.add(txtQuantidade);
        painelCadastro.add(new JLabel("Valor (R$):"));
        painelCadastro.add(txtValor);

        JButton btnAdicionar = new JButton("Adicionar Componente");
        painelCadastro.add(btnAdicionar);

        JButton btnGerarArvore = new JButton("Gerar Árvore e Calcular Total");
        painelCadastro.add(btnGerarArvore);

        add(painelCadastro, BorderLayout.NORTH);

        // Painel central - Visualização
        areaArvore = new JTextArea();
        areaArvore.setEditable(false);
        areaArvore.setFont(new Font("Consolas", Font.PLAIN, 14));
        add(new JScrollPane(areaArvore), BorderLayout.CENTER);

        // Painel inferior - Atualização de preço
        JPanel painelAtualizacao = new JPanel(new GridLayout(3, 2, 5, 5));
        painelAtualizacao.setBorder(BorderFactory.createTitledBorder("Atualizar Preço"));

        txtAtualizarNome = new JTextField();
        txtAtualizarValor = new JTextField();
        JButton btnAtualizar = new JButton("Atualizar e Recalcular");

        painelAtualizacao.add(new JLabel("Nome do componente:"));
        painelAtualizacao.add(txtAtualizarNome);
        painelAtualizacao.add(new JLabel("Novo valor (R$):"));
        painelAtualizacao.add(txtAtualizarValor);
        painelAtualizacao.add(btnAtualizar);

        add(painelAtualizacao, BorderLayout.SOUTH);

        // Ações dos botões
        btnAdicionar.addActionListener(e -> adicionarItem());
        btnGerarArvore.addActionListener(e -> gerarArvore());
        btnAtualizar.addActionListener(e -> atualizarPreco());

        setVisible(true);
    }

    private void adicionarItem() {
        try {
            String produto = txtProduto.getText().trim();
            String componente = txtComponente.getText().trim();
            String pai = txtPai.getText().trim();
            int qtd = Integer.parseInt(txtQuantidade.getText().trim());
            double valor = Double.parseDouble(txtValor.getText().trim());

            if (componente.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o nome do componente.");
                return;
            }

            itens.add(new br.com.projetoformula.ItemFormula(componente,
                    pai.isEmpty() ? null : pai,
                    qtd,
                    valor));

            if (!produto.isEmpty() && pai.isEmpty()) {
                boolean existe = itens.stream().anyMatch(i -> i.getNome().equals(produto));
                if (!existe) {
                    itens.add(new br.com.projetoformula.ItemFormula(produto, null, 1, valor));
                }
            }

            JOptionPane.showMessageDialog(this, "Componente adicionado com sucesso!");
            limparCampos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao adicionar: " + ex.getMessage());
        }
    }

    private void gerarArvore() {
        if (itens.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum item cadastrado.");
            return;
        }

        raiz = FormulaService.buildTree(itens);
        areaArvore.setText("");
        imprimirArvore(raiz, 0);

        double total = FormulaService.calcularTotal(raiz);
        areaArvore.append("\nValor total do produto: R$ " + String.format("%.2f", total));
    }

    private void imprimirArvore(ProdutoNode node, int nivel) {
        for (int i = 0; i < nivel; i++) areaArvore.append("  ");
        areaArvore.append("- " + node.getItem().getNome()
                + " (Qtd: " + node.getItem().getQuantidade()
                + ", Valor: R$ " + node.getItem().getValorUnitario() + ")\n");

        for (ProdutoNode filho : node.getFilhos()) {
            imprimirArvore(filho, nivel + 1);
        }
    }

    private void atualizarPreco() {
        if (raiz == null) {
            JOptionPane.showMessageDialog(this, "Gere a árvore antes de atualizar.");
            return;
        }

        try {
            String nome = txtAtualizarNome.getText().trim();
            double novoValor = Double.parseDouble(txtAtualizarValor.getText().trim());

            boolean atualizado = FormulaService.atualizarPreco(raiz, nome, novoValor);

            if (atualizado) {
                double total = FormulaService.calcularTotal(raiz);
                areaArvore.setText("");
                imprimirArvore(raiz, 0);
                areaArvore.append("\nNovo valor total do produto: R$ " + String.format("%.2f", total));
                JOptionPane.showMessageDialog(this, "Preço atualizado com sucesso!");
            } else {
                JOptionPane.showMessageDialog(this, "Componente não encontrado.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Valor inválido!");
        }
    }

    private void limparCampos() {
        txtComponente.setText("");
        txtPai.setText("");
        txtQuantidade.setText("");
        txtValor.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FormulaApp::new);
    }
}
