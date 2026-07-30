package br.com.refood.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import br.com.refood.model.Pedido;

public class PedidoDAO extends DAO {

    public PedidoDAO() {
        conectar();
    }

    public void finalize() {
        close();
    }

    public boolean insert(Pedido pedido) {
        boolean status = false;

        try {
            String sql = "INSERT INTO pedido " +
                    "(usuario_id, oferta_produto_id, quantidade, codigo, valor, status, data, horario) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement st = conexao.prepareStatement(sql);

            st.setInt(1, pedido.getUsuarioId());
            st.setInt(2, pedido.getOfertaProdutoId());
            st.setInt(3, pedido.getQuantidade());
            st.setString(4, pedido.getCodigo());
            st.setDouble(5, pedido.getValor());
            st.setString(6, pedido.getStatus());
            st.setDate(7, java.sql.Date.valueOf(pedido.getData()));
            st.setTime(8, java.sql.Time.valueOf(pedido.getHorario()));

            st.executeUpdate();
            st.close();

            status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public List<Pedido> listarPorUsuario(int usuarioId) {
        List<Pedido> pedidos = new ArrayList<>();

        try {
        	String sql =
        		    "SELECT p.*, " +
        		    "o.id AS oferta_id, " +
        		    "o.nome AS oferta_nome, " +
        		    "o.foto AS oferta_foto, " +
        		    "pr.nome AS produto_nome, " +
        		    "pr.foto AS produto_foto, " +
        		    "f.nome AS fornecedor_nome, " +
        		    "f.foto AS fornecedor_foto, " +
        		    "f.id AS fornecedor_id, " +
        		    "f.horario_fim, " +
        		    "o.horario_limite " +
        		    "FROM pedido p " +
        		    "JOIN oferta_produto op ON p.oferta_produto_id = op.id " +
        		    "JOIN produto pr ON op.produto_id = pr.id " +
        		    "JOIN oferta o ON op.oferta_id = o.id " +
        		    "JOIN fornecedor f ON o.fornecedor_id = f.id " +
        		    "WHERE p.usuario_id = ? " +
        		    "ORDER BY p.id DESC";

            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, usuarioId);

            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                Pedido p = new Pedido(
                    rs.getInt("id"),
                    rs.getInt("usuario_id"),
                    rs.getInt("oferta_produto_id"),
                    rs.getInt("quantidade"),
                    rs.getDouble("valor"),
                    rs.getString("status"),
                    rs.getString("codigo")
                );

                p.setData(rs.getString("data"));
                p.setHorario(rs.getString("horario"));
                p.setProdutoNome(rs.getString("produto_nome"));
                p.setProdutoFoto(rs.getString("produto_foto"));
                p.setFornecedorNome(rs.getString("fornecedor_nome"));
                p.setFotoFornecedor(rs.getString("fornecedor_foto"));
                p.setFornecedorId(rs.getInt("fornecedor_id"));
                p.setHorarioFim(
                	    rs.getString("horario_fim")
                	);
                p.setHorarioLimite(
                	    rs.getInt("horario_limite")
                	);
                
                OfertaDao ofertaDao = new OfertaDao();

                p.setProdutos(
                    ofertaDao.buscarProdutosDaOferta(
                        rs.getInt("oferta_id")
                    )
                );

                pedidos.add(p);
                
                p.setOfertaNome(
                	    rs.getString("oferta_nome")
                	);

                	p.setOfertaFoto(
                	    rs.getString("oferta_foto")
                	);
            }

            rs.close();
            st.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return pedidos;
    }

  
    public List<Pedido> listarPorFornecedor(int fornecedorId) {

        List<Pedido> pedidos = new ArrayList<>();

        try {

        	String sql =
        		    "SELECT p.*, " +
        		    "u.nome AS usuario_nome, " +
        		    "u.email AS usuario_email, " +
        		    "pr.nome AS produto_nome, " +
        		    "pr.foto AS produto_foto, " +
        		    "o.nome AS nome_oferta, " +
        		    "o.foto AS oferta_foto, " +
        		    "f.nome AS fornecedor_nome, " +
        		    "f.horario_fim, " +
        		    "o.horario_limite " +
        		    "FROM pedido p " +
        		    "JOIN usuario u ON p.usuario_id = u.id " +
        		    "JOIN oferta_produto op ON p.oferta_produto_id = op.id " +
        		    "JOIN produto pr ON op.produto_id = pr.id " +
        		    "JOIN oferta o ON op.oferta_id = o.id " +
        		    "JOIN fornecedor f ON o.fornecedor_id = f.id " +
        		    "WHERE o.fornecedor_id = ? " +
        		    "AND p.status <> 'CANCELADO' " +
        		    "ORDER BY p.id DESC";

            PreparedStatement st =
                conexao.prepareStatement(sql);

            st.setInt(1, fornecedorId);

            ResultSet rs = st.executeQuery();

            while (rs.next()) {

                Pedido p = new Pedido(
                    rs.getInt("id"),
                    rs.getInt("usuario_id"),
                    rs.getInt("oferta_produto_id"),
                    rs.getInt("quantidade"),
                    rs.getDouble("valor"),
                    rs.getString("status"),
                    rs.getString("codigo")
                );

                p.setData(
                    rs.getString("data")
                );

                p.setHorario(
                    rs.getString("horario")
                );

                // PRODUTO
                p.setProdutoNome(
                    rs.getString("produto_nome")
                );

                p.setProdutoFoto(
                    rs.getString("produto_foto")
                );

                // OFERTA
                p.setOfertaNome(
                    rs.getString("nome_oferta")
                );

                p.setOfertaFoto(
                    rs.getString("oferta_foto")
                );

                // FORNECEDOR
                p.setFornecedorNome(
                    rs.getString("fornecedor_nome")
                );

                // USUÁRIO
                p.setUsuarioNome(
                    rs.getString("usuario_nome")
                );

                p.setUsuarioEmail(
                    rs.getString("usuario_email")
                );
                
                p.setHorarioFim(
                	    rs.getString("horario_fim")
                	);

                	p.setHorarioLimite(
                	    rs.getInt("horario_limite")
                	);

                pedidos.add(p);
            }

            rs.close();
            st.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return pedidos;
    }

    public Pedido get(int id) {
        Pedido pedido = null;

        try {
            String sql = "SELECT * FROM pedido WHERE id = ?";

            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, id);

            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                pedido = new Pedido(
                    rs.getInt("id"),
                    rs.getInt("usuario_id"),
                    rs.getInt("oferta_produto_id"),
                    rs.getInt("quantidade"),
                    rs.getDouble("valor"),
                    rs.getString("status"),
                    rs.getString("codigo")
                );

                pedido.setData(rs.getString("data"));
                pedido.setHorario(rs.getString("horario"));
            }

            rs.close();
            st.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return pedido;
    }

    public boolean update(Pedido pedido) {
        boolean status = false;

        try {
            String sql = "UPDATE pedido SET status = ? WHERE id = ?";

            PreparedStatement st = conexao.prepareStatement(sql);

            st.setString(1, pedido.getStatus());
            st.setInt(2, pedido.getID());

            st.executeUpdate();
            st.close();

            status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public boolean retirar(int id) {
        boolean status = false;

        try {
            String sql = "UPDATE pedido SET status = 'RETIRADO' WHERE id = ?";

            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, id);

            st.executeUpdate();
            st.close();

            status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public boolean delete(int id) {
        boolean status = false;

        try {
            String sql = "DELETE FROM pedido WHERE id = ?";

            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, id);

            st.executeUpdate();
            st.close();

            status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public List<Pedido> listar() {
        return listarPorFornecedor(0);
    }
    
    
    public List<Pedido> listarPendentes() {

        List<Pedido> pedidos = new ArrayList<>();

        try {

            String sql =
                "SELECT p.*, " +
                "o.horario_limite, " +
                "f.horario_fim " +
                "FROM pedido p " +
                "JOIN oferta_produto op ON p.oferta_produto_id = op.id " +
                "JOIN oferta o ON op.oferta_id = o.id " +
                "JOIN fornecedor f ON o.fornecedor_id = f.id " +
                "WHERE p.status = 'PENDENTE'";

            PreparedStatement st =
                conexao.prepareStatement(sql);

            ResultSet rs = st.executeQuery();

            while (rs.next()) {

                Pedido p = new Pedido(
                    rs.getInt("id"),
                    rs.getInt("usuario_id"),
                    rs.getInt("oferta_produto_id"),
                    rs.getInt("quantidade"),
                    rs.getDouble("valor"),
                    rs.getString("status"),
                    rs.getString("codigo")
                );

                p.setData(rs.getString("data"));
                p.setHorario(rs.getString("horario"));

                p.setHorarioLimite(
                    rs.getInt("horario_limite")
                );

                p.setHorarioFim(
                    rs.getString("horario_fim")
                );

                pedidos.add(p);
            }

            rs.close();
            st.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return pedidos;
    }
    
    
    
    public void expirarPedido(int idPedido, int idOferta, int quantidade) {

        String sqlPedido =
            "UPDATE pedido SET status='CANCELADO' WHERE id=?";

        String sqlOferta =
            "UPDATE oferta SET quantidade = quantidade + ? WHERE id=?";

        try {

            PreparedStatement ps1 =
                conexao.prepareStatement(sqlPedido);

            ps1.setInt(1, idPedido);

            ps1.executeUpdate();

            PreparedStatement ps2 =
                conexao.prepareStatement(sqlOferta);

            ps2.setInt(1, quantidade);
            ps2.setInt(2, idOferta);

            ps2.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    
    public boolean pedidoJaAvaliado(
    	    int pedidoId
    	){

    	    String sql =
    	        "SELECT COUNT(*) " +
    	        "FROM avaliacao " +
    	        "WHERE pedido_id = ?";

    	    try{

    	        PreparedStatement ps =
    	            conexao.prepareStatement(sql);

    	        ps.setInt(
    	            1,
    	            pedidoId
    	        );

    	        ResultSet rs =
    	            ps.executeQuery();

    	        if(
    	            rs.next()
    	        ){

    	            boolean avaliado =
    	                rs.getInt(1) > 0;

    	            rs.close();
    	            ps.close();

    	            return avaliado;

    	        }

    	        rs.close();
    	        ps.close();

    	    }catch(Exception e){

    	        e.printStackTrace();

    	    }

    	    return false;

    	}
}