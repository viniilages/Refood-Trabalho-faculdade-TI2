package br.com.refood.model;



public class Usuario {

    private int id;
    private String nome;
    private String email;
    private String senha;
    private String telefone;
    private String endereco;
    private Double lat;
    private Double lon;
    private String foto;
    private String dataCadastro;

    public Usuario() {}

    public Usuario(int id, String nome, String email, String senha,
                   String telefone, String endereco, Double lat,
                   Double lon, String foto, String dataCadastro) {

        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.telefone = telefone;
        this.endereco = endereco;
        this.lat = lat;
        this.lon = lon;
        this.foto = foto;
        this.dataCadastro = dataCadastro;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public Double getLat() { return lat; }
    public void setLat(Double lat) { this.lat = lat; }

    public Double getLon() { return lon; }
    public void setLon(Double lon) { this.lon = lon; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }

    public String getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(String dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}