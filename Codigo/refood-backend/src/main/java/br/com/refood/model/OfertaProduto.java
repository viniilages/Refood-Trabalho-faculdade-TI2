package br.com.refood.model;

public class OfertaProduto {

    private int id;
    private int oferta_id;
    private int produto_id;
    private int quantidade;

    public OfertaProduto() {}

    public OfertaProduto(
        int id,
        int oferta_id,
        int produto_id,
        int quantidade
    ) {
        this.id = id;
        this.oferta_id = oferta_id;
        this.produto_id = produto_id;
        this.quantidade = quantidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOfertaId() {
        return oferta_id;
    }

    public void setOfertaId(int oferta_id) {
        this.oferta_id = oferta_id;
    }

    public int getProdutoId() {
        return produto_id;
    }

    public void setProdutoId(int produto_id) {
        this.produto_id = produto_id;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}