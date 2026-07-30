package br.com.refood.service;

import br.com.refood.dao.EstabelecimentoDao;
import java.util.List;
import br.com.refood.model.Estabelecimento;

import spark.Request;
import spark.Response;

import java.io.InputStream;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import java.sql.Time;

import javax.servlet.http.Part;

import org.mindrot.jbcrypt.BCrypt;
public class EstabelecimentoService {

    private EstabelecimentoDao dao =
        new EstabelecimentoDao();
    
    private Time parseHorario(String horario) {
        if (horario == null) return null;

        horario = horario.trim();

        if (horario.isEmpty()) return null;

        // Se vier HH:mm:ss → corta
        if (horario.length() == 8) {
            horario = horario.substring(0, 5);
        }

        // Se vier H:mm → corrige
        if (horario.matches("\\d{1}:\\d{2}")) {
            horario = "0" + horario;
        }

        // Agora GARANTIDO HH:mm
        return Time.valueOf(horario + ":00");
    }

    public Object cadastrar(
        Request request,
        Response response
    ) {

        try {

            Estabelecimento est =
                new Estabelecimento();

            est.setNome(
                request.queryParams("nome")
            );

            est.setCnpj(
                request.queryParams("cnpj")
            );

            est.setTelefone(
                request.queryParams("telefone")
            );

            est.setEmail(
                request.queryParams("email")
            );
            String senha =
            	    request.queryParams("senha");

            	String senhaHash =
            	    BCrypt.hashpw(
            	        senha,
            	        BCrypt.gensalt()
            	    );

            	est.setSenha(
            	    senhaHash
            	);
            est.setEndereco(
                request.queryParams("endereco")
            );

			// ADICIONADO
			String latitude =
    			request.queryParams("latitude");

			String longitude =
    			request.queryParams("longitude");

			if (latitude != null) {
    			est.setLatitude(
        		Double.parseDouble(latitude)
    		);
			}

			if (longitude != null) {
    			est.setLongitude(
        		Double.parseDouble(longitude)
    		);
			}

            est.setDescricao(
                request.queryParams("descricao")
            );

            String horarioComeco =
                request.queryParams(
                    "horarioComeco"
                );

            String horarioFim =
                request.queryParams(
                    "horarioFim"
                );

            
            
            est.setHorarioComeco(
            	    parseHorario(request.queryParams("horarioComeco"))
            	);

            	est.setHorarioFim(
            	    parseHorario(request.queryParams("horarioFim"))
            	);
            
            
            
       
            
            Part arquivoFoto =
                request.raw().getPart("foto");

            if (arquivoFoto != null &&
                arquivoFoto.getSize() > 0) {

                String nomeArquivo =
                    System.currentTimeMillis()
                    + "_"
                    + arquivoFoto.getSubmittedFileName();

                String caminho =
                    "uploads/imagens/"
                    + nomeArquivo;

                InputStream input =
                    arquivoFoto.getInputStream();

                Files.copy(
                    input,
                    Paths.get(caminho),
                    StandardCopyOption.REPLACE_EXISTING
                );

                est.setFoto(nomeArquivo);
            }

            if (est.getNome() == null ||
                est.getNome().trim().isEmpty()) {

                response.status(400);

                return "Nome obrigatório!";
            }

            boolean sucesso =
                dao.inserir(est);

            if (sucesso) {

                response.status(201);

                return "Fornecedor cadastrado!";
            }

            response.status(500);

            return "Erro ao cadastrar!";

        } catch (Exception e) {

            e.printStackTrace();

            response.status(500);

            return "Erro: " + e.getMessage();
        }
    }
    
    
    public Object login(
    	    Request request,
    	    Response response
    	) {

    	    try {

    	        String email =
    	            request.queryParams("email");

    	        String senha =
    	            request.queryParams("senha");

    	        if (email == null ||
    	            email.trim().isEmpty()) {

    	            response.status(400);

    	            return "Email obrigatório!";
    	        }

    	        if (senha == null ||
    	            senha.trim().isEmpty()) {

    	            response.status(400);

    	            return "Senha obrigatória!";
    	        }

    	        Estabelecimento est =
    	            dao.autenticar(email, senha);

    	        if (est == null) {

    	            response.status(401);

    	            return "Email ou senha inválidos!";
    	        }

    	        response.type("application/json");
    	        response.status(200);

    	        String horarioComeco =
    	        	    est.getHorarioComeco() == null
    	        	    ? ""
    	        	    : est.getHorarioComeco()
    	        	        .toString()
    	        	        .substring(0, 5);

    	        	String horarioFim =
    	        	    est.getHorarioFim() == null
    	        	    ? ""
    	        	    : est.getHorarioFim()
    	        	        .toString()
    	        	        .substring(0, 5);

    	        	String json =
    	        			"{"
    	        			+ "\"id\":" + est.getId() + ","
    	        			+ "\"nome\":\"" + escaparJson(est.getNome()) + "\","
    	        			+ "\"cnpj\":\"" + escaparJson(est.getCnpj()) + "\","
    	        			+ "\"telefone\":\"" + escaparJson(est.getTelefone()) + "\","
    	        			+ "\"email\":\"" + escaparJson(est.getEmail()) + "\","
    	        			+ "\"endereco\":\"" + escaparJson(est.getEndereco()) + "\","
    	        			+ "\"foto\":\"" + escaparJson(est.getFoto()) + "\","
    	        			+ "\"descricao\":\"" + escaparJson(est.getDescricao()) + "\","
    	        			+ "\"horarioComeco\":\"" + horarioComeco + "\","
    	        			+ "\"horarioFim\":\"" + horarioFim + "\""
    	        			+ "}";
    	        return json;

    	    } catch (Exception e) {

    	        e.printStackTrace();

    	        response.status(500);

    	        return "Erro no login!";
    	    }
    	}
    
    public Object listar(
    	    Request request,
    	    Response response
    	) {

    	    try {

    	        List<Estabelecimento> lista =
    	            dao.listar();

    	        response.type(
    	            "application/json"
    	        );

    	        StringBuilder json =
    	            new StringBuilder("[");

    	        for (int i = 0;
    	             i < lista.size();
    	             i++) {

    	            Estabelecimento est =
    	                lista.get(i);

    	            json.append("{")
    	            .append("\"id\":").append(est.getId()).append(",")
    	            .append("\"nome\":\"").append(escaparJson(est.getNome())).append("\",")
    	            .append("\"foto\":\"").append(escaparJson(est.getFoto())).append("\",")
						// ADICIONADO
					.append("\"latitude\":").append(est.getLatitude()).append(",")
					.append("\"longitude\":").append(est.getLongitude()).append(",")
					
    	            .append("\"horarioComeco\":\"")
    	            .append(
    	                est.getHorarioComeco() == null
    	                    ? ""
    	                    : est.getHorarioComeco().toString().substring(0, 5)
    	            )
    	            .append("\",")

    	            .append("\"horarioFim\":\"")
    	            .append(
    	                est.getHorarioFim() == null
    	                    ? ""
    	                    : est.getHorarioFim().toString().substring(0, 5)
    	            )
    	            .append("\"")

    	            .append("}");
    	            if (i <
    	                lista.size() - 1) {
    	                json.append(",");
    	            }
    	        }

    	        json.append("]");

    	        return json.toString();

    	    } catch (Exception e) {

    	        response.status(500);

    	        return "Erro ao listar!";
    	    }
    	}
    
    
    
    public Object buscarPorId(
            Request request,
            Response response
        ) {

            try {

                int id =
                    Integer.parseInt(
                        request.params(":id")
                    );

                Estabelecimento est =
                    dao.buscarPorId(id);

                if (est == null) {

                    response.status(404);

                    return "Estabelecimento não encontrado.";
                }

                response.type("application/json");
                response.status(200);

                String horarioComeco =
                	    est.getHorarioComeco() == null
                	        ? ""
                	        : est.getHorarioComeco().toString().substring(0, 5);

                	String horarioFim =
                	    est.getHorarioFim() == null
                	        ? ""
                	        : est.getHorarioFim().toString().substring(0, 5);

                	String json =
                	    "{"
                	    + "\"id\":" + est.getId() + ","
                	    + "\"nome\":\"" + escaparJson(est.getNome()) + "\","
                	    + "\"cnpj\":\"" + escaparJson(est.getCnpj()) + "\","
                	    + "\"telefone\":\"" + escaparJson(est.getTelefone()) + "\","
                	    + "\"email\":\"" + escaparJson(est.getEmail()) + "\","
                	    + "\"endereco\":\"" + escaparJson(est.getEndereco()) + "\","
                	    + "\"descricao\":\"" + escaparJson(est.getDescricao()) + "\","
                	    + "\"foto\":\"" + escaparJson(est.getFoto()) + "\","
                	    + "\"horarioComeco\":\"" + escaparJson(horarioComeco) + "\","
                	    + "\"horarioFim\":\"" + escaparJson(horarioFim) + "\""
                	    + "}";
                return json;

            } catch (NumberFormatException e) {

                response.status(400);

                return "ID inválido.";

            } catch (Exception e) {

                e.printStackTrace();

                response.status(500);

                return "Erro ao buscar estabelecimento.";
            }
        }

        private String escaparJson(String valor) {

            if (valor == null) {
                return "";
            }

            return valor
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", " ")
                .replace("\r", " ");
        }
        
        
        
        public Object atualizar(
        	    Request request,
        	    Response response
        	) {

        	    try {

        	        int id =
        	            Integer.parseInt(
        	                request.params(":id")
        	            );

        	        Estabelecimento est =
        	            dao.buscarPorId(id);

        	        if (est == null) {

        	            response.status(404);

        	            return "Estabelecimento não encontrado.";
        	        }

        	        est.setNome(
        	            request.queryParams("nome")
        	        );

        	        est.setTelefone(
        	            request.queryParams("telefone")
        	        );

        	        est.setEmail(
        	            request.queryParams("email")
        	        );

        	        String novaSenha =
        	        	    request.queryParams("senha");

        	        	if (
        	        	    novaSenha != null &&
        	        	    !novaSenha.trim().isEmpty()
        	        	) {

        	        	    est.setSenha(
        	        	        BCrypt.hashpw(
        	        	            novaSenha,
        	        	            BCrypt.gensalt()
        	        	        )
        	        	    );
        	        	}

        	        est.setEndereco(
        	            request.queryParams("endereco")
        	        );

        	        est.setDescricao(
        	            request.queryParams("descricao")
        	        );

        	        est.setHorarioComeco(
        	            parseHorario(
        	                request.queryParams(
        	                    "horarioComeco"
        	                )
        	            )
        	        );

        	        est.setHorarioFim(
        	            parseHorario(
        	                request.queryParams(
        	                    "horarioFim"
        	                )
        	            )
        	        );

        	        String fotoAtual =
        	            request.queryParams(
        	                "fotoAtual"
        	            );

        	        est.setFoto(fotoAtual);

        	        Part arquivoFoto =
        	            request.raw().getPart("foto");

        	        if (
        	            arquivoFoto != null &&
        	            arquivoFoto.getSize() > 0
        	        ) {

        	            String nomeArquivo =
        	                System.currentTimeMillis()
        	                + "_"
        	                + arquivoFoto
        	                    .getSubmittedFileName();

        	            String caminho =
        	                "uploads/imagens/"
        	                + nomeArquivo;

        	            InputStream input =
        	                arquivoFoto.getInputStream();

        	            Files.copy(
        	                input,
        	                Paths.get(caminho),
        	                StandardCopyOption
        	                    .REPLACE_EXISTING
        	            );

        	            est.setFoto(nomeArquivo);
        	        }

        	        boolean sucesso =
        	            dao.atualizar(est);

        	        if (!sucesso) {

        	            response.status(500);

        	            return "Erro ao atualizar.";
        	        }

        	        response.status(200);

        	        return "Estabelecimento atualizado!";

        	    } catch (Exception e) {

        	        e.printStackTrace();

        	        response.status(500);

        	        return "Erro: " + e.getMessage();
        	    }
        	}
}