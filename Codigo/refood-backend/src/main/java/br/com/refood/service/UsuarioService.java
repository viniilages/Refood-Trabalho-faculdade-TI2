package br.com.refood.service;

import com.google.gson.Gson;
import org.mindrot.jbcrypt.BCrypt;
import br.com.refood.dao.UsuarioDao;
import br.com.refood.model.Usuario;
import spark.Request;
import spark.Response;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;

import javax.servlet.http.Part;

public class UsuarioService {

    private UsuarioDao usuarioDAO = new UsuarioDao();
    private Gson gson = new Gson();

    public Object cadastrar(Request request, Response response) {

        try {

            request.attribute(
                "org.eclipse.jetty.multipartConfig",
                new javax.servlet.MultipartConfigElement("temp")
            );

            Usuario usuario = new Usuario();


            usuario.setNome(request.queryParams("nome"));
            usuario.setEmail(request.queryParams("email"));
            String senhaHash =
            		BCrypt.hashpw(
            		request.queryParams("senha"),
            		BCrypt.gensalt()
            		);

            		usuario.setSenha(
            		senhaHash
            		);
            usuario.setTelefone(request.queryParams("telefone"));
            usuario.setEndereco(request.queryParams("endereco"));

            String lat = request.queryParams("lat");
            String lon = request.queryParams("lon");

            if (lat != null && !lat.isEmpty()) {
                usuario.setLat(Double.parseDouble(lat));
            }

            if (lon != null && !lon.isEmpty()) {
                usuario.setLon(Double.parseDouble(lon));
            }


            javax.servlet.http.Part arquivo = request.raw().getPart("foto");

            String nomeFoto = "default.png";

            if (arquivo != null && arquivo.getSize() > 0) {

                nomeFoto = System.currentTimeMillis() + "_" + arquivo.getSubmittedFileName();

                Path pasta = Paths.get("uploads/imagens");
                Files.createDirectories(pasta);

                Path caminho = pasta.resolve(nomeFoto);

                Files.copy(
                    arquivo.getInputStream(),
                    caminho,
                    StandardCopyOption.REPLACE_EXISTING
                );
            }

            usuario.setFoto(nomeFoto);

     
            if (usuario.getNome() == null || usuario.getNome().trim().isEmpty()) {
                response.status(400);
                return "Nome é obrigatório!";
            }

            if (usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()) {
                response.status(400);
                return "Email é obrigatório!";
            }

            if (!usuario.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                response.status(400);
                return "Email inválido!";
            }

            if (usuario.getSenha() == null || usuario.getSenha().trim().isEmpty()) {
                response.status(400);
                return "Senha é obrigatória!";
            }

            if (usuario.getSenha().length() < 6) {
                response.status(400);
                return "A senha deve ter pelo menos 6 caracteres!";
            }

            if (usuario.getTelefone() == null || usuario.getTelefone().trim().isEmpty()) {
                response.status(400);
                return "Telefone é obrigatório!";
            }

            if (usuario.getEndereco() == null || usuario.getEndereco().trim().isEmpty()) {
                response.status(400);
                return "Endereço é obrigatório!";
            }

            if (usuarioDAO.emailExiste(usuario.getEmail())) {
                response.status(400);
                return "Email já cadastrado!";
            }

           
            usuario.setDataCadastro(LocalDate.now().toString());

            boolean sucesso = usuarioDAO.inserir(usuario);

            if (sucesso) {
                response.status(201);
                return "Usuário cadastrado com sucesso!";
            } else {
                response.status(500);
                return "Erro ao cadastrar usuário!";
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.status(500);
            return "Erro interno: " + e.getMessage();
        }
    }
    public String listar() {
        return gson.toJson(usuarioDAO.listar());
    }
    
    public Object atualizar(Request request, Response response) {

        try {
            int id = Integer.parseInt(request.params(":id"));

            Usuario usuario = new Usuario();
            usuario.setId(id);

            usuario.setNome(request.queryParams("nome"));
            usuario.setEmail(request.queryParams("email"));
            usuario.setSenha(request.queryParams("senha"));
            usuario.setTelefone(request.queryParams("telefone"));
            usuario.setEndereco(request.queryParams("endereco"));

            
            Part arquivo = request.raw().getPart("foto");
            String fotoAtual = request.queryParams("fotoAtual");

            if (arquivo != null && arquivo.getSize() > 0) {

                String nomeOriginal = arquivo.getSubmittedFileName();
                String extensao = nomeOriginal.substring(nomeOriginal.lastIndexOf("."));
                String novoNome = System.currentTimeMillis() + extensao;

                Path pasta = Paths.get("uploads/imagens");
                Files.createDirectories(pasta);

                Path destino = pasta.resolve(novoNome);
                Files.copy(
                    arquivo.getInputStream(),
                    destino,
                    StandardCopyOption.REPLACE_EXISTING
                );

                usuario.setFoto(novoNome);
            } else {
                usuario.setFoto(fotoAtual);
            }

            boolean ok = usuarioDAO.atualizar(usuario);

            response.status(ok ? 200 : 500);
            return ok ? "Usuário atualizado" : "Erro ao atualizar";

        } catch (Exception e) {
            e.printStackTrace();
            response.status(500);
            return "Erro interno";
        }
    }

    public Object login(Request request, Response response) {

        Usuario dadosLogin = gson.fromJson(request.body(), Usuario.class);

        if (dadosLogin.getEmail() == null || dadosLogin.getEmail().trim().isEmpty()) {
            response.status(400);
            return "Email é obrigatório!";
        }

        if (dadosLogin.getSenha() == null || dadosLogin.getSenha().trim().isEmpty()) {
            response.status(400);
            return "Senha é obrigatória!";
        }

        Usuario usuario = usuarioDAO.login(
            dadosLogin.getEmail(),
            dadosLogin.getSenha()
        );

        if (usuario != null) {

            response.status(200);
            response.type("application/json");

            return gson.toJson(usuario);

        } else {

            response.status(401);
            return "Email ou senha inválidos!";
        }
    }
}