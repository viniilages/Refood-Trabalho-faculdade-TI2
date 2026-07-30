package br.com.refood.dao;

import br.com.refood.model.Produto;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDao extends DAO {

    public ProdutoDao() {
        super();
        conectar();
    }

    
    public boolean inserir(Produto p) {
        try {
            String sql = "INSERT INTO produto (nome, descricao, foto) VALUES (?, ?, ?)";
            PreparedStatement st = conexao.prepareStatement(sql);

            st.setString(1, p.getNome());
            st.setString(2, p.getDescricao());
            st.setString(3, p.getFoto());

            st.executeUpdate();
            st.close();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<Produto> listar() {

        List<Produto> lista = new ArrayList<>();

        try {
            String sql = "SELECT * FROM produto";
            PreparedStatement st = conexao.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                Produto p = new Produto(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getString("foto")
                );
                lista.add(p);
            }

            rs.close();
            st.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}