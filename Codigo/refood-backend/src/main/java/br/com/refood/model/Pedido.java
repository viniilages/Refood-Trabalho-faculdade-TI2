package br.com.refood.model;

import java.util.List;
import java.util.List;
import br.com.refood.model.Produto;

public class Pedido {

    private int id;
    private int usuarioId;
    private int ofertaProdutoId;
    private int quantidade;
    private double valor;
    private String status;
    private String data;    
    private String horario; 
    private String codigo;
    private int horarioLimite;
    
    private String produtoNome;
    private String produtoFoto;
    private String fornecedorNome;
    private String fotoFornecedor;
    private int fornecedorId;
    private String horarioFim;
    private String ofertaNome;
    private String ofertaFoto;
    private List<Produto> produtos;
    private String usuarioNome;
    private String usuarioEmail;
   

    
    
    public String getHorarioFim() {
        return horarioFim;
    }
    public void setHorarioFim(String horarioFim) {
        this.horarioFim = horarioFim;
    }
    public String getProdutoNome() {
		return produtoNome;
	}


	public void setProdutoNome(String produtoNome) {
		this.produtoNome = produtoNome;
	}


	public String getProdutoFoto() {
		return produtoFoto;
	}


	public void setProdutoFoto(String produtoFoto) {
		this.produtoFoto = produtoFoto;
	}


	public String getFornecedorNome() {
		return fornecedorNome;
	}


	public void setFornecedorNome(String fornecedorNome) {
		this.fornecedorNome = fornecedorNome;
	}


	public String getFotoFornecedor() {
		return fotoFornecedor;
	}


	public void setFotoFornecedor(String fotoFornecedor) {
		this.fotoFornecedor = fotoFornecedor;
	}


	public int getFornecedorId() {
		return fornecedorId;
	}


	public void setFornecedorId(int fornecedorId) {
		this.fornecedorId = fornecedorId;
	}

	

	public Pedido() {}

   
    public Pedido(int usuarioId, int ofertaProdutoId, int quantidade,
                  double valor, String status, String codigo) {
        this.usuarioId = usuarioId;
        this.ofertaProdutoId = ofertaProdutoId;
        this.quantidade = quantidade;
        this.valor = valor;
        this.status = status;
        this.codigo = codigo;
    }

 
    public Pedido(int id, int usuarioId, int ofertaProdutoId, int quantidade,
                  double valor, String status, String codigo) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.ofertaProdutoId = ofertaProdutoId;
        this.quantidade = quantidade;
        this.valor = valor;
        this.status = status;
        this.codigo = codigo;
    }

    public int getID() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public int getOfertaProdutoId() { return ofertaProdutoId; }
    public void setOfertaProdutoId(int ofertaProdutoId) { this.ofertaProdutoId = ofertaProdutoId; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }



    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    
    public int getHorarioLimite() {
        return horarioLimite;
    }
    
    public void setHorarioLimite(int horarioLimite) {
        this.horarioLimite = horarioLimite;
    }

  
    @Override
    public String toString() {
        return "Pedido ID: " + id +
               " | Usuario: " + usuarioId +
               " | Valor: R$" + valor +
               " | Status: " + status +
               " | Código: " + codigo;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Pedido) {
            return this.id == ((Pedido) obj).id;
        }
        return false;
    }
    
    public String getOfertaNome() {
        return ofertaNome;
    }

    public void setOfertaNome(String ofertaNome) {
        this.ofertaNome = ofertaNome;
    }

    public String getUsuarioNome() {
        return usuarioNome;
    }

    public void setUsuarioNome(String usuarioNome) {
        this.usuarioNome = usuarioNome;
    }

    public String getUsuarioEmail() {
        return usuarioEmail;
    }

    public void setUsuarioEmail(String usuarioEmail) {
        this.usuarioEmail = usuarioEmail;
    }
    public String getOfertaFoto() {
        return ofertaFoto;
    }

    public void setOfertaFoto(String ofertaFoto) {
        this.ofertaFoto = ofertaFoto;
    }
    
    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }
}