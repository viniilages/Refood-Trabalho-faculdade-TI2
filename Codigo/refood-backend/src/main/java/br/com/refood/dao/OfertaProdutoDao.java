package br.com.refood.dao;

import br.com.refood.model.OfertaProduto;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OfertaProdutoDao extends DAO {

    public OfertaProdutoDao() {
        super();
        conectar();
    }

    public List<OfertaProduto> listar() {
        List<OfertaProduto> lista = new ArrayList<>();

        try {
            String sql = "SELECT id, oferta_id, produto_id FROM oferta_produto ORDER BY id DESC";
            PreparedStatement st = conexao.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
            	lista.add(
            		    new OfertaProduto(
            		        rs.getInt("id"),
            		        rs.getInt("oferta_id"),
            		        rs.getInt("produto_id"),
            		        rs.getInt("quantidade")
            		    )
            		);}

            rs.close();
            st.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
    
 // =======================================
 // DIMINUIR QUANTIDADE DA OFERTA_PRODUTO
 // =======================================
 public boolean diminuirQuantidade(int ofertaProdutoId, int quantidade) {

     try {

         String sql =
             "UPDATE oferta_produto " +
             "SET quantidade = quantidade - ? " +
             "WHERE id = ? AND quantidade >= ?";

         PreparedStatement ps =
             conexao.prepareStatement(sql);

         ps.setInt(1, quantidade);
         ps.setInt(2, ofertaProdutoId);
         ps.setInt(3, quantidade);

         int linhas = ps.executeUpdate();
         ps.close();

         return linhas > 0; // só true se tinha estoque suficiente

     } catch (Exception e) {
         e.printStackTrace();
     }

     return false;
 }


//=======================================
//DEVOLVER QUANTIDADE (CANCELADO / EXPIRADO)
//=======================================
public boolean devolverQuantidade(int ofertaProdutoId, int quantidade) {

 try {

     String sql =
         "UPDATE oferta_produto " +
         "SET quantidade = quantidade + ? " +
         "WHERE id = ?";

     PreparedStatement ps =
         conexao.prepareStatement(sql);

     ps.setInt(1, quantidade);
     ps.setInt(2, ofertaProdutoId);

     int linhas = ps.executeUpdate();
     ps.close();

     return linhas > 0;

 } catch (Exception e) {
     e.printStackTrace();
 }

 return false;
}}
