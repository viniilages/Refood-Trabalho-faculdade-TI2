package br.com.refood.model;

import java.util.List;

public class Oferta {

    private int id;
    private String nome;
    private double preco_base;
    private double preco_promocional;
    private String validade;
    private int quantidade;
    private String status;
    private String data_i;
    private String data_f;
    private int horario_limite;
    private String foto;
    private String tipo;
    private String descricao;
    private int fornecedor_id;
    private String fornecedorNome;
    private String fornecedorFoto;

    public String getFornecedorNome() {
		return fornecedorNome;
	}

	public void setFornecedorNome(String fornecedorNome) {
		this.fornecedorNome = fornecedorNome;
	}

	public String getFornecedorFoto() {
		return fornecedorFoto;
	}

	public void setFornecedorFoto(String fornecedorFoto) {
		this.fornecedorFoto = fornecedorFoto;
	}

	public Oferta() {}

    public Oferta(int id,String nome,String tipo,double preco_base,double preco_promocional,String validade,int quantidade,String status,
String data_i,String data_f,int horario_limite,String foto,int fornecedor_id
    	) {
        this.id = id;
        this.nome = nome;
        this.preco_base = preco_base;
        this.preco_promocional = preco_promocional;
        this.validade = validade;
        this.quantidade = quantidade;
        this.status = status;
        this.data_i = data_i;
        this.data_f = data_f;
        this.horario_limite = horario_limite;
        this.foto = foto;
        this.tipo = tipo;
        this.fornecedor_id = fornecedor_id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPrecoBase() { return preco_base; }
    public void setPrecoBase(double preco_base) { this.preco_base = preco_base; }

    public double getPrecoPromocional() { return preco_promocional; }
    public void setPrecoPromocional(double preco_promocional) { this.preco_promocional = preco_promocional; }

    public String getValidade() { return validade; }
    public void setValidade(String validade) { this.validade = validade; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDataI() { return data_i; }
    public void setDataI(String data_i) { this.data_i = data_i; }

    public String getDataF() { return data_f; }
    public void setDataF(String data_f) { this.data_f = data_f; }

    public int getHorarioLimite() { return horario_limite; }
    public void setHorarioLimite(int horario_limite) { this.horario_limite = horario_limite; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }

    public int getFornecedorId() { return fornecedor_id; }
    public void setFornecedorId(int fornecedor_id) { this.fornecedor_id = fornecedor_id; }
    
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	
	private List<Produto> produtos;

	public List<Produto> getProdutos() {
	    return produtos;
	}

	public void setProdutos(List<Produto> produtos) {
	    this.produtos = produtos;
	}
	


    
    
}
