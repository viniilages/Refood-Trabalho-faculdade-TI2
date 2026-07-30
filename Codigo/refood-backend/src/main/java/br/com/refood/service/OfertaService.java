package br.com.refood.service;

import br.com.refood.dao.OfertaDao;
import br.com.refood.dao.OfertaProdutoDao;
import br.com.refood.model.Oferta;

import com.google.gson.Gson;

import spark.Request;
import spark.Response;

import javax.servlet.MultipartConfigElement;
import javax.servlet.http.Part;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

public class OfertaService {

    private OfertaDao ofertaDao =
        new OfertaDao();

    private OfertaProdutoDao ofertaProdutoDao =
        new OfertaProdutoDao();

    private Gson gson =
        new Gson();

    public Object cadastrar(
        Request request,
        Response response
    ) {

        try {

            request.attribute(
                "org.eclipse.jetty.multipartConfig",
                new MultipartConfigElement("temp")
            );

           
            String[] produtosIds =
                request.raw()
                    .getParameterValues("produtos_ids");

            if (
                produtosIds == null ||
                produtosIds.length == 0
            ) {

                response.status(400);

                return "Selecione pelo menos um produto.";
            }

            Oferta oferta =
                new Oferta();

            oferta.setNome(
                valorOuVazio(
                    request.queryParams("nome")
                )
            );
            
            oferta.setDescricao(
            	    valorOuVazio(
            	        request.queryParams("descricao")
            	    )
            	);

            oferta.setTipo(
                valorOuVazio(
                    request.queryParams("tipo")
                )
            );

            oferta.setPrecoBase(
                parseDouble(
                    request.queryParams("preco_base"),
                    -1
                )
            );

            oferta.setPrecoPromocional(
                parseDouble(
                    request.queryParams("preco_promocional"),
                    -1
                )
            );

            oferta.setValidade(
                valorOuVazio(
                    request.queryParams("validade")
                )
            );

            oferta.setQuantidade(
                parseInt(
                    request.queryParams("quantidade"),
                    0
                )
            );

            oferta.setStatus(
                valorOuPadrao(
                    request.queryParams("status"),
                    "ATIVA"
                )
            );

            oferta.setDataI(
                valorOuPadrao(
                    request.queryParams("data_i"),
                    LocalDate.now().toString()
                )
            );

            oferta.setDataF(
                valorOuVazio(
                    request.queryParams("data_f")
                )
            );

            oferta.setHorarioLimite(
            	    parseInt(
            	        request.queryParams("horario_limite"),
            	        0
            	    )
            	);

            oferta.setFornecedorId(
                parseInt(
                    request.queryParams("fornecedor_id"),
                    1
                )
            );

            // VALIDAÇÕES

            if (oferta.getNome().isEmpty()) {

                response.status(400);

                return "Nome da oferta é obrigatório.";
            }

            if (oferta.getTipo().isEmpty()) {

                response.status(400);

                return "Categoria da oferta é obrigatória.";
            }

            if (oferta.getPrecoBase() < 0) {

                response.status(400);

                return "Preço base inválido.";
            }

            if (oferta.getPrecoPromocional() < 0) {

                response.status(400);

                return "Preço promocional inválido.";
            }

            if (
                oferta.getPrecoPromocional() >
                oferta.getPrecoBase()
            ) {

                response.status(400);

                return
                    "Preço promocional não pode ser maior que preço base.";
            }

            if (oferta.getQuantidade() <= 0) {

                response.status(400);

                return
                    "Quantidade precisa ser maior que zero.";
            }

            // FOTO

            String nomeFoto =
                salvarFoto(request);

            oferta.setFoto(nomeFoto);

            // LISTA DE PRODUTOS

            List<Integer> listaProdutos =
                new ArrayList<>();

            for (String id : produtosIds) {

                try {

                    listaProdutos.add(
                        Integer.parseInt(id)
                    );

                } catch (Exception e) {

                    System.out.println(
                        "ID inválido: " + id
                    );
                }
            }

            if (listaProdutos.isEmpty()) {

                response.status(400);

                return "Nenhum produto válido enviado.";
            }

            // CADASTRAR

            int ofertaId =
                ofertaDao.inserirOfertaCompleta(
                    oferta,
                    listaProdutos,
                    oferta.getQuantidade()
                );

            if (ofertaId > 0) {

                response.status(201);

                response.type("application/json");

                return
                    "{\"msg\":\"Oferta cadastrada com sucesso\",\"oferta_id\":"
                    + ofertaId +
                    "}";
            }

            response.status(500);

            return "Erro ao cadastrar oferta.";

        } catch (Exception e) {

            e.printStackTrace();

            response.status(500);

            return
                "Erro interno: " +
                e.getMessage();
        }
    }

    public Object listar(
        Request request,
        Response response
    ) {

        response.type("application/json");

        return gson.toJson(
            ofertaDao.listarOfertasCompletas()
        );
    }

    public Object listarProdutos(
        Request request,
        Response response
    ) {

        response.type("application/json");

        return gson.toJson(
            ofertaDao.listarProdutos()
        );
    }

    public Object listarProdutoOferta(
        Request request,
        Response response
    ) {

        response.type("application/json");

        return gson.toJson(
            ofertaProdutoDao.listar()
        );
    }

    public Object deletar(
        Request request,
        Response response
    ) {

        try {

            int ofertaId =
                Integer.parseInt(
                    request.params(":id")
                );

            boolean ok =
                ofertaDao.deletarPorOfertaProduto(
                    ofertaId
                );

            response.status(
                ok ? 200 : 404
            );

            return ok
                ? "Oferta removida."
                : "Oferta não encontrada.";

        } catch (Exception e) {

            e.printStackTrace();

            response.status(500);

            return "Erro interno.";
        }
    }

    private String salvarFoto(
        Request request
    ) {

        try {

            Part arquivo =
                request.raw().getPart("foto");

            if (
                arquivo == null ||
                arquivo.getSize() <= 0
            ) {

                return "";
            }

            String nomeFoto =
                System.currentTimeMillis()
                + "_"
                + arquivo.getSubmittedFileName();

            Path pasta =
                Paths.get("uploads/imagens");

            Files.createDirectories(pasta);

            Files.copy(
                arquivo.getInputStream(),
                pasta.resolve(nomeFoto),
                StandardCopyOption.REPLACE_EXISTING
            );

            return nomeFoto;

        } catch (Exception e) {

            return "";
        }
    }

    private int parseInt(
        String valor,
        int padrao
    ) {

        try {

            if (
                valor == null ||
                valor.trim().isEmpty()
            ) {

                return padrao;
            }

            return Integer.parseInt(valor);

        } catch (Exception e) {

            return padrao;
        }
    }

    private double parseDouble(
        String valor,
        double padrao
    ) {

        try {

            if (
                valor == null ||
                valor.trim().isEmpty()
            ) {

                return padrao;
            }

            return Double.parseDouble(
                valor.replace(',', '.')
            );

        } catch (Exception e) {

            return padrao;
        }
    }

    private String valorOuVazio(
        String valor
    ) {

        return valor == null
            ? ""
            : valor.trim();
    }

    private String valorOuPadrao(
        String valor,
        String padrao
    ) {

        String seguro =
            valorOuVazio(valor);

        return seguro.isEmpty()
            ? padrao
            : seguro;
    }
    
    public Object atualizar(
    	    Request request,
    	    Response response
    	) {

    	    try {

    	        request.attribute(
    	            "org.eclipse.jetty.multipartConfig",
    	            new MultipartConfigElement("temp")
    	        );

    	        Oferta oferta =
    	            new Oferta();

    	        oferta.setId(
    	            Integer.parseInt(
    	                request.params(":id")
    	            )
    	        );

    	        oferta.setNome(
    	            request.queryParams("nome")
    	        );

    	        oferta.setTipo(
    	            request.queryParams("tipo")
    	        );

    	        oferta.setPrecoBase(
    	            Double.parseDouble(
    	                request.queryParams(
    	                    "preco_base"
    	                )
    	            )
    	        );

    	        oferta.setPrecoPromocional(
    	            Double.parseDouble(
    	                request.queryParams(
    	                    "preco_promocional"
    	                )
    	            )
    	        );

    	        oferta.setValidade(
    	            request.queryParams(
    	                "validade"
    	            )
    	        );

    	        oferta.setStatus(
    	            request.queryParams(
    	                "status"
    	            )
    	        );

    	        oferta.setDataF(
    	            request.queryParams(
    	                "data_f"
    	            )
    	        );

    	        oferta.setHorarioLimite(
    	        	    parseInt(
    	        	        request.queryParams(
    	        	            "horario_limite"
    	        	        ),
    	        	        0
    	        	    )
    	        	);
    	        String fotoAtual =
    	        	    request.queryParams("foto_atual");

    	        	String nomeFoto =
    	        	    salvarFoto(request);

    	        	if (
    	        	    nomeFoto != null &&
    	        	    !nomeFoto.isEmpty()
    	        	) {

    	        	    oferta.setFoto(nomeFoto);

    	        	} else {

    	        	    oferta.setFoto(fotoAtual);
    	        	}
    	        boolean ok =
    	            ofertaDao.atualizarOferta(
    	                oferta
    	            );

    	        response.status(
    	            ok ? 200 : 404
    	        );

    	        return ok

    	            ?

    	            "Oferta atualizada."

    	            :

    	            "Oferta não encontrada.";

    	    } catch (Exception e) {

    	        e.printStackTrace();

    	        response.status(500);

    	        return "Erro ao atualizar.";
    	    }
    	}
    
    public Object listarProdutosOferta(Request req, Response res) {

        int ofertaId =
            Integer.parseInt(req.params(":id"));

        res.type("application/json");

        return gson.toJson(
            ofertaDao.listarProdutosPorOferta(ofertaId)
        );
    }
}