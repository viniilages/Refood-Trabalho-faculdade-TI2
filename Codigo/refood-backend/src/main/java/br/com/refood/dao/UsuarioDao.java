
package br.com.refood.dao;

import br.com.refood.model.Usuario;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDao extends DAO {

    public UsuarioDao() {
        super();
        conectar();
    }

    public boolean inserir(Usuario usuario) {

        boolean status = false;

        try {

            String sql = "INSERT INTO usuario " +
                    "(nome, email, senha, telefone, endereco, lat, lon, foto, data_cadastro) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement st = conexao.prepareStatement(sql);

            st.setString(1, usuario.getNome());
            st.setString(2, usuario.getEmail());
            st.setString(3, usuario.getSenha());
            st.setString(4, usuario.getTelefone());
            st.setString(5, usuario.getEndereco());

            if (usuario.getLat() != null) {
                st.setDouble(6, usuario.getLat());
            } else {
                st.setNull(6, java.sql.Types.DOUBLE);
            }

            if (usuario.getLon() != null) {
                st.setDouble(7, usuario.getLon());
            } else {
                st.setNull(7, java.sql.Types.DOUBLE);
            }

            st.setString(8, usuario.getFoto());
            st.setDate(9, java.sql.Date.valueOf(usuario.getDataCadastro()));

            st.executeUpdate();
            st.close();

            status = true;

        } catch (SQLException e) {
            System.out.println("Erro ao inserir usuário: " + e.getMessage());
        }

        return status;
    }

    public boolean emailExiste(String email) {

        System.out.println("Verificando email: " + email);

        boolean existe = false;

        try {

            String sql = "SELECT id FROM usuario WHERE email = ?";
            PreparedStatement st = conexao.prepareStatement(sql);

            st.setString(1, email);

            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                existe = true;
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("Existe? " + existe);

        return existe;
    }

    public Usuario login(
    		String email,
    		String senha
    		){

    		Usuario usuario = null;

    		try{

    		String sql =
    		"SELECT * FROM usuario WHERE email=?";

    		PreparedStatement st =
    		conexao.prepareStatement(sql);

    		st.setString(
    		1,
    		email
    		);

    		ResultSet rs =
    		st.executeQuery();

    		if(rs.next()){

    		String senhaBanco =
    		rs.getString(
    		"senha"
    		);

    		if(
    		BCrypt.checkpw(
    		senha,
    		senhaBanco
    		)
    		){

    		usuario =
    		new Usuario(

    		rs.getInt("id"),

    		rs.getString("nome"),

    		rs.getString("email"),

    		null,

    		rs.getString("telefone"),

    		rs.getString("endereco"),

    		rs.getObject("lat") != null
    		? rs.getDouble("lat")
    		: null,

    		rs.getObject("lon") != null
    		? rs.getDouble("lon")
    		: null,

    		rs.getString("foto"),

    		rs.getString("data_cadastro")

    		);

    		}

    		}

    		rs.close();
    		st.close();

    		}catch(Exception e){

    		e.printStackTrace();

    		}

    		return usuario;

    		}
    public List<Usuario> listar() {

        List<Usuario> usuarios = new ArrayList<>();

        try {
            String sql = "SELECT * FROM usuario";
            PreparedStatement st = conexao.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                Usuario usuario = new Usuario(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("senha"),
                    rs.getString("telefone"),
                    rs.getString("endereco"),
                    rs.getObject("lat") != null ? rs.getDouble("lat") : null,
                    rs.getObject("lon") != null ? rs.getDouble("lon") : null,
                    rs.getString("foto"),
                    rs.getString("data_cadastro")
                );
                usuarios.add(usuario);
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarios;
    }
    
    public boolean atualizar(Usuario u) {

        boolean status = false;

        try {

            String sql;

            // altera senha apenas se digitou
            if (
                u.getSenha() != null &&
                !u.getSenha().trim().isEmpty()
            ) {

                sql =
                "UPDATE usuario SET " +
                "nome=?, email=?, senha=?, telefone=?, endereco=?, foto=? " +
                "WHERE id=?";

            } else {

                sql =
                "UPDATE usuario SET " +
                "nome=?, email=?, telefone=?, endereco=?, foto=? " +
                "WHERE id=?";
            }

            PreparedStatement st =
                conexao.prepareStatement(sql);

            st.setString(1, u.getNome());
            st.setString(2, u.getEmail());

            if (
                u.getSenha() != null &&
                !u.getSenha().trim().isEmpty()
            ) {

                st.setString(
                    3,
                    BCrypt.hashpw(
                        u.getSenha(),
                        BCrypt.gensalt()
                    )
                );

                st.setString(4, u.getTelefone());
                st.setString(5, u.getEndereco());
                st.setString(6, u.getFoto());
                st.setInt(7, u.getId());

            } else {

                st.setString(3, u.getTelefone());
                st.setString(4, u.getEndereco());
                st.setString(5, u.getFoto());
                st.setInt(6, u.getId());
            }

            st.executeUpdate();

            st.close();

            status = true;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return status;
    }
}
