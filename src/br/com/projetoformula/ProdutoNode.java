package br.com.projetoformula;

import java.util.ArrayList;
import java.util.List;

public class ProdutoNode {
    private br.com.projetoformula.ItemFormula item;
    private List<ProdutoNode> filhos = new ArrayList<>();

    public ProdutoNode(br.com.projetoformula.ItemFormula item) {
        this.item = item;
    }

    public br.com.projetoformula.ItemFormula getItem() {
        return item;
    }

    public List<ProdutoNode> getFilhos() {
        return filhos;
    }

    public void addFilho(ProdutoNode filho) {
        filhos.add(filho);
    }
}
