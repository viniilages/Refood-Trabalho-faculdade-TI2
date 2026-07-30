package br.com.refood.dao;

import br.com.refood.model.Avaliacao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AvaliacaoDao extends DAO {

    public AvaliacaoDao() {
        super();
        conectar();
    }

    public boolean inserir(Avaliacao avaliacao) {
        boolean status = false;

        try {
            String sql =
                "INSERT INTO avaliacao " +
                "(usuario_id, fornecedor_id, pedido_id, nota, comentario) " +
                "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement st = conexao.prepareStatement(sql);

            st.setInt(1, avaliacao.getUsuarioId());
            st.setInt(2, avaliacao.getFornecedorId());

            if (avaliacao.getPedidoId() == null) {
                st.setNull(3, java.sql.Types.INTEGER);
            } else {
                st.setInt(3, avaliacao.getPedidoId());
            }

            st.setInt(4, avaliacao.getNota());
            st.setString(5, avaliacao.getComentario());

            st.executeUpdate();
            st.close();

            atualizarNotaFornecedor(avaliacao.getFornecedorId());

            status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public List<Avaliacao> listarPorFornecedor(int fornecedorId) {
        List<Avaliacao> lista = new ArrayList<>();

        try {
            String sql =
                "SELECT a.*, u.nome AS usuario_nome " +
                "FROM avaliacao a " +
                "JOIN usuario u ON a.usuario_id = u.id " +
                "WHERE a.fornecedor_id = ? " +
                "ORDER BY a.id DESC";

            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, fornecedorId);

            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                Avaliacao avaliacao = new Avaliacao();

                avaliacao.setId(rs.getInt("id"));
                avaliacao.setUsuarioId(rs.getInt("usuario_id"));
                avaliacao.setFornecedorId(rs.getInt("fornecedor_id"));

                int pedidoId = rs.getInt("pedido_id");
                avaliacao.setPedidoId(rs.wasNull() ? null : pedidoId);

                avaliacao.setNota(rs.getInt("nota"));
                avaliacao.setComentario(rs.getString("comentario"));
                avaliacao.setDataAvaliacao(rs.getString("data_avaliacao"));
                avaliacao.setUsuarioNome(rs.getString("usuario_nome"));

                lista.add(avaliacao);
            }

            rs.close();
            st.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public boolean existePorPedido(int pedidoId) {
        boolean existe = false;

        try {
            String sql = "SELECT id FROM avaliacao WHERE pedido_id = ?";

            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, pedidoId);

            ResultSet rs = st.executeQuery();

            existe = rs.next();

            rs.close();
            st.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return existe;
    }

    public double buscarNotaFornecedor(int fornecedorId) {
        double nota = 0;

        try {
            String sql = "SELECT COALESCE(nota, 0) AS nota FROM fornecedor WHERE id = ?";

            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, fornecedorId);

            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                nota = rs.getDouble("nota");
            }

            rs.close();
            st.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return nota;
    }

    public void atualizarNotaFornecedor(int fornecedorId) {
        try {
            String sql =
                "UPDATE fornecedor SET nota = " +
                "(SELECT COALESCE(ROUND(AVG(nota)::numeric, 2), 0) FROM avaliacao WHERE fornecedor_id = ?) " +
                "WHERE id = ?";

            PreparedStatement st = conexao.prepareStatement(sql);
            st.setInt(1, fornecedorId);
            st.setInt(2, fornecedorId);

            st.executeUpdate();
            st.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean pedidoJaAvaliado(int pedidoId) {

        try {

            String sql =
                "SELECT COUNT(*) FROM avaliacao WHERE pedido_id = ?";

            PreparedStatement st =
                conexao.prepareStatement(sql);

            st.setInt(1, pedidoId);

            ResultSet rs =
                st.executeQuery();

            if(rs.next()){

                return rs.getInt(1) > 0;

            }

        } catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }
    
    
    public double mediaFornecedor(int fornecedorId) {

        String sql =
            "SELECT COALESCE(AVG(nota),0) AS media " +
            "FROM avaliacao " +
            "WHERE fornecedor_id = ?";

        try {

            PreparedStatement ps =
                conexao.prepareStatement(sql);

            ps.setInt(1, fornecedorId);

            ResultSet rs =
                ps.executeQuery();

            if (rs.next()) {

                return rs.getDouble("media");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return 0;
    }
}
