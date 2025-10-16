package br.com.projetoformula;

public class ItemFormula {
    private String nome;
    private String componentePai;
    private int quantidade;
    private double valorUnitario;

    public ItemFormula(String nome, String componentePai, int quantidade, double valorUnitario) {
        this.nome = nome;
        this.componentePai = componentePai;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
    }

    public String getNome() {
        return nome;
    }

    public String getComponentePai() {
        return componentePai;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }
}
