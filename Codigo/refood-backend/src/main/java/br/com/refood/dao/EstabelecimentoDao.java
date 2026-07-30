package br.com.refood.dao;

import java.sql.PreparedStatement;
import org.mindrot.jbcrypt.BCrypt;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.refood.model.Estabelecimento;

public class EstabelecimentoDao extends DAO {

    public EstabelecimentoDao() {

        super();
        conectar();
    }

    public boolean inserir(Estabelecimento est) {

        boolean status = false;

        try {
            //MODIFICADO
            String sql =
             "INSERT INTO fornecedor " +
             "(nome, cnpj, telefone, email, senha, endereco, latitude, longitude, descricao, foto, horario_comeco, horario_fim) " +
             "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps =
                conexao.prepareStatement(sql);
            // MODIFICADO
            ps.setString(1, est.getNome());
            ps.setString(2, est.getCnpj());
            ps.setString(3, est.getTelefone());
            ps.setString(4, est.getEmail());
            ps.setString(5, est.getSenha());    
            ps.setString(6, est.getEndereco());

            ps.setDouble(7, est.getLatitude());
            ps.setDouble(8, est.getLongitude());

            ps.setString(9, est.getDescricao());
            ps.setString(10, est.getFoto());

            ps.setTime(11, est.getHorarioComeco());
            ps.setTime(12, est.getHorarioFim());

            ps.executeUpdate();
            ps.close();

            status = true;

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }

        return status;
    }

    public Estabelecimento autenticar(
        String email,
        String senha
    ) {

        Estabelecimento est = null;

        try {

        	String sql =
        			"SELECT * FROM fornecedor " +
        			"WHERE email = ?";

            PreparedStatement ps =
                conexao.prepareStatement(sql);

            ps.setString(1, email);
       

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {

                String senhaBanco =
                    rs.getString("senha");

                if (
                    !BCrypt.checkpw(
                        senha,
                        senhaBanco
                    )
                ) {

                    rs.close();
                    ps.close();

                    return null;
                }

                est = new Estabelecimento();

                est.setId(
                    rs.getInt("id")
                );

                est.setNome(
                    rs.getString("nome")
                );

                est.setCnpj(
                    rs.getString("cnpj")
                );

                est.setTelefone(
                    rs.getString("telefone")
                );

                est.setEmail(
                    rs.getString("email")
                );

                est.setEndereco(
                    rs.getString("endereco")
                );

                est.setDescricao(
                    rs.getString("descricao")
                );

                est.setFoto(
                    rs.getString("foto")
                );

                est.setHorarioComeco(
                    rs.getTime(
                        "horario_comeco"
                    )
                );

                est.setHorarioFim(
                    rs.getTime(
                        "horario_fim"
                    )
                );
            }

            if (rs.next()) {

                est = new Estabelecimento();

                est.setId(rs.getInt("id"));
                est.setNome(rs.getString("nome"));
                est.setCnpj(rs.getString("cnpj"));
                est.setTelefone(rs.getString("telefone"));
                est.setEmail(rs.getString("email"));
                est.setEndereco(rs.getString("endereco"));
                est.setDescricao(rs.getString("descricao"));
                est.setFoto(rs.getString("foto"));
                est.setHorarioComeco(rs.getTime("horario_comeco"));
                est.setHorarioFim(rs.getTime("horario_fim"));
                est.setSenha(rs.getString("senha"));
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {

            System.out.println(
                "Erro no login: "
                + e.getMessage()
            );
        }

        return est;
    }
    
    public List<Estabelecimento> listar() {

        List<Estabelecimento> lista =
            new ArrayList<>();

        try {
            // ALTERADO
        	String sql =
            "SELECT id, nome, foto, latitude, longitude, horario_comeco, horario_fim FROM fornecedor";

            PreparedStatement ps =
                conexao.prepareStatement(sql);

            ResultSet rs =
                ps.executeQuery();

            while (rs.next()) {

                Estabelecimento est =
                    new Estabelecimento();

                est.setId(
                    rs.getInt("id")
                );

                est.setNome(
                    rs.getString("nome")
                );

                est.setFoto(
                    rs.getString("foto")
                );
                
                //ADICIONADO
                est.setLatitude(
                rs.getDouble("latitude")
                );

                est.setLongitude(
                rs.getDouble("longitude")
                );

                est.setHorarioComeco(rs.getTime("horario_comeco"));
                est.setHorarioFim(rs.getTime("horario_fim"));

                lista.add(est);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {

            System.out.println(
                "Erro ao listar: "
                + e.getMessage()
            );
        }

        return lista;
    }
    
    public Estabelecimento buscarPorId(int id) {

        Estabelecimento est = null;

        try {

        	String sql =
        			"SELECT * FROM fornecedor WHERE id = ?";

            PreparedStatement ps =
                conexao.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs =
                ps.executeQuery();

            if (rs.next()) {

                est = new Estabelecimento();

                est.setId(rs.getInt("id"));
                est.setNome(rs.getString("nome"));
                est.setCnpj(rs.getString("cnpj"));
                est.setTelefone(rs.getString("telefone"));
                est.setEmail(rs.getString("email"));
                est.setEndereco(rs.getString("endereco"));
                est.setDescricao(rs.getString("descricao"));
                est.setFoto(rs.getString("foto"));
                est.setHorarioComeco(rs.getTime("horario_comeco"));
                est.setHorarioFim(rs.getTime("horario_fim"));
                est.setSenha(
                		rs.getString("senha")
                		);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {

            System.out.println(
                "Erro ao buscar estabelecimento: "
                + e.getMessage()
            );
        }

        return est;
    }
    
    public Estabelecimento getByFornecedor(int fornecedorId) {

        String sql = "SELECT * FROM fornecedor WHERE id = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, fornecedorId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Estabelecimento e = new Estabelecimento();
                e.setId(rs.getInt("id"));
                e.setNome(rs.getString("nome"));
                e.setHorarioFim(rs.getTime("horario_fim"));
                return e;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    
    
    public boolean atualizar(Estabelecimento est) {

        boolean status = false;

        try {

            String sql =
                "UPDATE fornecedor SET " +
                "nome = ?, " +
                "telefone = ?, " +
                "email = ?, " +
                "senha = ?, " +
                "endereco = ?, " +
                "descricao = ?, " +
                "foto = ?, " +
                "horario_comeco = ?, " +
                "horario_fim = ? " +
                "WHERE id = ?";

            PreparedStatement ps =
                conexao.prepareStatement(sql);

            ps.setString(1, est.getNome());
            ps.setString(2, est.getTelefone());
            ps.setString(3, est.getEmail());
            ps.setString(4, est.getSenha());
            ps.setString(5, est.getEndereco());
            ps.setString(6, est.getDescricao());
            ps.setString(7, est.getFoto());

            ps.setTime(8, est.getHorarioComeco());
            ps.setTime(9, est.getHorarioFim());

            ps.setInt(10, est.getId());

            ps.executeUpdate();

            ps.close();

            status = true;

        } catch (Exception e) {

            System.out.println(
                "Erro ao atualizar: " +
                e.getMessage()
            );
        }

        return status;
    }
}