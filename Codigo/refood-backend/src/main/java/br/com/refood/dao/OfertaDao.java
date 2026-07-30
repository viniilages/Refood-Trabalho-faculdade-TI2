package br.com.refood.dao;

import br.com.refood.model.Oferta;
import br.com.refood.model.Produto;

import java.sql.Timestamp;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;

public class OfertaDao extends DAO {

    public OfertaDao() {

        super();
        conectar();
    }

    public int inserirOferta(Oferta oferta) {

        int idGerado = 0;

        try {

            String sql =
                "INSERT INTO oferta " +
                "(" +
                "nome, " +
                "descricao, " +
                "tipo, " +
                "preco_base, " +
                "preco_promocional, " +
                "validade, " +
                "status, " +
                "data_inicio, " +
                "data_fim, " +
                "horario_limite, " +
                "foto, " +
                "fornecedor_id" +
                ") " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps =
                conexao.prepareStatement(
                    sql,
                    PreparedStatement.RETURN_GENERATED_KEYS
                );

            ps.setString(
                1,
                oferta.getNome()
            );

            ps.setString(
                2,
                oferta.getDescricao()
            );

            ps.setString(
                3,
                oferta.getTipo()
            );

            ps.setDouble(
                4,
                oferta.getPrecoBase()
            );

            ps.setDouble(
                5,
                oferta.getPrecoPromocional()
            );

            ps.setDate(
                6,
                Date.valueOf(
                    oferta.getValidade()
                )
            );

            ps.setString(
                7,
                oferta.getStatus()
            );

            ps.setTimestamp(
                8,
                Timestamp.valueOf(
                    oferta.getDataI() +
                    " 00:00:00"
                )
            );

            if (
                oferta.getDataF() != null &&
                !oferta.getDataF().isEmpty()
            ) {

                ps.setTimestamp(
                    9,
                    Timestamp.valueOf(
                        oferta.getDataF() +
                        " 00:00:00"
                    )
                );

            } else {

                ps.setTimestamp(9, null);
            }

            ps.setInt(
            	    10,
            	    oferta.getHorarioLimite()
            	);

            ps.setString(
                11,
                oferta.getFoto()
            );

            ps.setInt(
                12,
                oferta.getFornecedorId()
            );

            ps.executeUpdate();

            ResultSet rs =
                ps.getGeneratedKeys();

            if (rs.next()) {

                idGerado =
                    rs.getInt(1);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return idGerado;
    }

    public boolean inserirProdutoOferta(
        int ofertaId,
        int produtoId,
        int quantidade
    ) {

        boolean status = false;

        try {

            String sql =
                "INSERT INTO oferta_produto " +
                "(" +
                "oferta_id, " +
                "produto_id, " +
                "quantidade" +
                ") " +
                "VALUES (?, ?, ?)";

            PreparedStatement ps =
                conexao.prepareStatement(sql);

            ps.setInt(1, ofertaId);
            ps.setInt(2, produtoId);
            ps.setInt(3, quantidade);

            ps.executeUpdate();
            ps.close();

            status = true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return status;
    }

    public int inserirOfertaCompleta(
        Oferta oferta,
        List<Integer> produtosIds,
        int quantidade
    ) {

        int ofertaId =
            inserirOferta(oferta);

        if (ofertaId <= 0) {

            return 0;
        }

        for (Integer produtoId : produtosIds) {

            inserirProdutoOferta(
                ofertaId,
                produtoId,
                quantidade
            );
        }

        return ofertaId;
    }

    public List<Oferta> listarOfertasCompletas() {

        List<Oferta> lista =
            new ArrayList<>();

        try {

        	String sql =
        		    "SELECT " +
        		    "o.id, " +
        		    "o.nome, " +
        		    "o.descricao, " +
        		    "o.tipo, " +
        		    "o.preco_base, " +
        		    "o.preco_promocional, " +
        		    "o.validade, " +
        		    "o.status, " +
        		    "o.data_inicio, " +
        		    "o.data_fim, " +
        		    "o.horario_limite, " +
        		    "o.foto, " +
        		    "o.fornecedor_id, " +

        		    "f.nome AS fornecedor_nome, " +
        		    "f.foto AS fornecedor_foto, " +

        		    "COALESCE(SUM(op.quantidade),0) AS quantidade " +

        		    "FROM oferta o " +
        		    "LEFT JOIN oferta_produto op ON o.id = op.oferta_id " +
        		    "LEFT JOIN fornecedor f ON f.id = o.fornecedor_id " +

        		    "GROUP BY " +
        		    "o.id, o.nome, o.descricao, o.tipo, " +
        		    "o.preco_base, o.preco_promocional, " +
        		    "o.validade, o.status, o.data_inicio, " +
        		    "o.data_fim, o.horario_limite, o.foto, " +
        		    "o.fornecedor_id, f.nome, f.foto " +

        		    "ORDER BY o.id DESC";

            PreparedStatement ps =
                conexao.prepareStatement(sql);

            ResultSet rs =
                ps.executeQuery();

            while (rs.next()) {

                Oferta oferta =
                    new Oferta();
                
                oferta.setFornecedorId(
                	    rs.getInt("fornecedor_id")
                	);

                	oferta.setFornecedorNome(
                	    rs.getString("fornecedor_nome")
                	);

                	oferta.setFornecedorFoto(
                	    rs.getString("fornecedor_foto")
                	);
                
                

                oferta.setId(
                    rs.getInt("id")
                );

                oferta.setNome(
                    rs.getString("nome")
                );

                oferta.setDescricao(
                    rs.getString("descricao")
                );

                oferta.setTipo(
                    rs.getString("tipo")
                );

                oferta.setPrecoBase(
                    rs.getDouble("preco_base")
                );

                oferta.setPrecoPromocional(
                    rs.getDouble("preco_promocional")
                );

                oferta.setValidade(
                    rs.getString("validade")
                );

                oferta.setStatus(
                    rs.getString("status")
                );

                oferta.setDataI(
                    rs.getString("data_inicio")
                );

                oferta.setDataF(
                    rs.getString("data_fim")
                );

                oferta.setHorarioLimite(
                	    rs.getInt("horario_limite")
                	);

                oferta.setFoto(
                    rs.getString("foto")
                );

                oferta.setFornecedorId(
                    rs.getInt("fornecedor_id")
                );

                oferta.setQuantidade(
                    rs.getInt("quantidade")
                );
                
                oferta.setProdutos(
                	    buscarProdutosDaOferta(
                	        oferta.getId()
                	    )
                	);
                
               
                lista.add(oferta);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lista;
    }

    public boolean deletarPorOfertaProduto(
        int ofertaId
    ) {

        boolean status = false;

        try {

            String sqlRelacao =
                "DELETE FROM oferta_produto " +
                "WHERE oferta_id = ?";

            PreparedStatement psRelacao =
                conexao.prepareStatement(
                    sqlRelacao
                );

            psRelacao.setInt(1, ofertaId);

            psRelacao.executeUpdate();
            psRelacao.close();

            String sqlOferta =
                "DELETE FROM oferta " +
                "WHERE id = ?";

            PreparedStatement psOferta =
                conexao.prepareStatement(
                    sqlOferta
                );

            psOferta.setInt(1, ofertaId);

            int linhas =
                psOferta.executeUpdate();

            psOferta.close();

            status =
                linhas > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return status;
    }

    public List<String> listarProdutos() {

        List<String> lista =
            new ArrayList<>();

        try {

            String sql =
                "SELECT nome " +
                "FROM produto " +
                "ORDER BY nome";

            PreparedStatement ps =
                conexao.prepareStatement(sql);

            ResultSet rs =
                ps.executeQuery();

            while (rs.next()) {

                lista.add(
                    rs.getString("nome")
                );
            }

            rs.close();
            ps.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lista;
    }

    public boolean atualizarOferta(
    	    Oferta oferta
    	) {

    	    boolean status = false;

    	    try {

    	    	String sql =
    	    		    "UPDATE oferta SET " +
    	    		    "nome=?, " +
    	    		    "descricao=?, " +
    	    		    "tipo=?, " +
    	    		    "preco_base=?, " +
    	    		    "preco_promocional=?, " +
    	    		    "validade=?, " +
    	    		    "status=?, " +
    	    		    "data_fim=?, " +
    	    		    "horario_limite=?, " +
    	    		    "foto=? " +
    	    		    "WHERE id=?";

    	        PreparedStatement ps =
    	            conexao.prepareStatement(sql);

    	        ps.setString(1, oferta.getNome());
    	        ps.setString(2, oferta.getDescricao());
    	        ps.setString(3, oferta.getTipo());
    	        ps.setDouble(4, oferta.getPrecoBase());
    	        ps.setDouble(5, oferta.getPrecoPromocional());

    	        ps.setDate(
    	            6,
    	            Date.valueOf(oferta.getValidade())
    	        );

    	        ps.setString(7, oferta.getStatus());

    	        if (
    	            oferta.getDataF() != null &&
    	            !oferta.getDataF().isEmpty()
    	        ) {
    	            ps.setTimestamp(
    	                8,
    	                Timestamp.valueOf(oferta.getDataF() + " 00:00:00")
    	            );
    	        } else {
    	            ps.setTimestamp(8, null);
    	        }

    	        ps.setInt(9, oferta.getHorarioLimite());

    	        ps.setString(
    	            10,
    	            oferta.getFoto()
    	        );

    	        ps.setInt(
    	            11,
    	            oferta.getId()
    	        );

    	        int linhas = ps.executeUpdate();

    	        ps.close();

    	        status = linhas > 0;

    	    } catch (Exception e) {
    	        e.printStackTrace();
    	    }

    	    return status;
    	}
    public List<Integer> listarIdsPorOferta(int ofertaId) {

        List<Integer> lista = new ArrayList<>();

        try {

            String sql =
                "SELECT produto_id FROM oferta_produto WHERE oferta_id = ?";

            PreparedStatement ps =
                conexao.prepareStatement(sql);

            ps.setInt(1, ofertaId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(rs.getInt("produto_id"));
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public List<java.util.Map<String, Integer>> listarProdutosPorOferta(int ofertaId) {
        List<java.util.Map<String, Integer>> lista = new ArrayList<>();
        try {
            String sql =
                "SELECT id, produto_id " +
                "FROM oferta_produto " +
                "WHERE oferta_id = ?";
            PreparedStatement ps =
                conexao.prepareStatement(sql);
            ps.setInt(1, ofertaId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                java.util.Map<String, Integer> item = new java.util.HashMap<>();
                item.put("id", rs.getInt("id"));
                item.put("produto_id", rs.getInt("produto_id"));
                item.put("oferta_id", ofertaId);
                lista.add(item);
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public void limparProdutosDaOferta(int ofertaId) {

        try {
            String sql = "DELETE FROM oferta_produto WHERE oferta_id = ?";

            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, ofertaId);
            ps.executeUpdate();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    

 public Oferta getByOfertaProduto(int ofertaProdutoId) {

     try {

         String sql =
             "SELECT " +
             "o.id, " +
             "o.nome, " +
             "o.descricao, " +
             "o.tipo, " +
             "o.preco_base, " +
             "o.preco_promocional, " +
             "o.validade, " +
             "o.status, " +
             "o.data_inicio, " +
             "o.data_fim, " +
             "o.horario_limite, " +
             "o.foto, " +
             "o.fornecedor_id, " +
             "op.quantidade " +
             "FROM oferta o " +
             "JOIN oferta_produto op ON op.oferta_id = o.id " +
             "WHERE op.id = ?";

         PreparedStatement ps =
             conexao.prepareStatement(sql);

         ps.setInt(1, ofertaProdutoId);

         ResultSet rs = ps.executeQuery();

         if (rs.next()) {

             Oferta oferta = new Oferta();

             oferta.setId(rs.getInt("id"));
             oferta.setNome(rs.getString("nome"));
             oferta.setDescricao(rs.getString("descricao"));
             oferta.setTipo(rs.getString("tipo"));
             oferta.setPrecoBase(rs.getDouble("preco_base"));
             oferta.setPrecoPromocional(rs.getDouble("preco_promocional"));
             oferta.setValidade(rs.getString("validade"));
             oferta.setStatus(rs.getString("status"));
             oferta.setDataI(rs.getString("data_inicio"));
             oferta.setDataF(rs.getString("data_fim"));

            
             oferta.setHorarioLimite(
            		    rs.getInt("horario_limite")
            		);
             oferta.setFoto(rs.getString("foto"));
             oferta.setFornecedorId(rs.getInt("fornecedor_id"));

           
             oferta.setQuantidade(rs.getInt("quantidade"));

             rs.close();
             ps.close();

             return oferta;
         }

         rs.close();
         ps.close();

     } catch (Exception e) {
         e.printStackTrace();
     }

     return null;
 }
 
 
 public List<Produto> buscarProdutosDaOferta(int ofertaId) {

	    List<Produto> lista = new ArrayList<>();

	    try {

	        String sql =
	            "SELECT p.id, p.nome, p.foto " +
	            "FROM produto p " +
	            "INNER JOIN oferta_produto op " +
	            "ON p.id = op.produto_id " +
	            "WHERE op.oferta_id = ?";

	        PreparedStatement ps =
	            conexao.prepareStatement(sql);

	        ps.setInt(1, ofertaId);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            Produto produto = new Produto();

	            produto.setId(
	                rs.getInt("id")
	            );

	            produto.setNome(
	                rs.getString("nome")
	            );

	            produto.setFoto(
	                rs.getString("foto")
	            );

	            lista.add(produto);
	        }

	        rs.close();
	        ps.close();

	    } catch (Exception e) {

	        e.printStackTrace();
	    }

	    return lista;
	}
}