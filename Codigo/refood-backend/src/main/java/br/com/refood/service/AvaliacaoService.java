package br.com.refood.service;

import br.com.refood.dao.AvaliacaoDao;
import br.com.refood.model.Avaliacao;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import spark.Request;
import spark.Response;

import java.util.List;

public class AvaliacaoService {

    private AvaliacaoDao dao = new AvaliacaoDao();
    private Gson gson = new GsonBuilder().serializeNulls().create();

    public Object cadastrar(Request request, Response response) {
        try {
            JsonObject body = JsonParser.parseString(request.body()).getAsJsonObject();

            int usuarioId = body.get("usuario_id").getAsInt();
            int fornecedorId = body.get("fornecedor_id").getAsInt();
            int nota = body.get("nota").getAsInt();
            Integer pedidoId = null;
            String comentario = null;

            if (body.has("pedido_id") && !body.get("pedido_id").isJsonNull()) {
                pedidoId = body.get("pedido_id").getAsInt();
            }

            if (body.has("comentario") && !body.get("comentario").isJsonNull()) {
                comentario = body.get("comentario").getAsString();
            }

            if (nota < 1 || nota > 5) {
                response.status(400);
                response.type("application/json");
                return "{\"erro\":\"Nota deve ser entre 1 e 5\"}";
            }

            if (pedidoId != null && dao.existePorPedido(pedidoId)) {
                response.status(400);
                response.type("application/json");
                return "{\"erro\":\"Pedido já avaliado\"}";
            }

            Avaliacao avaliacao = new Avaliacao();

            avaliacao.setUsuarioId(usuarioId);
            avaliacao.setFornecedorId(fornecedorId);
            avaliacao.setPedidoId(pedidoId);
            avaliacao.setNota(nota);
            avaliacao.setComentario(comentario);

            boolean ok = dao.inserir(avaliacao);

            response.type("application/json");

            if (ok) {
                response.status(201);
                return "{\"msg\":\"Avaliação cadastrada com sucesso\"}";
            }

            response.status(500);
            return "{\"erro\":\"Erro ao cadastrar avaliação\"}";

        } catch (Exception e) {
            e.printStackTrace();
            response.status(500);
            response.type("application/json");
            return "{\"erro\":\"Erro ao cadastrar avaliação\"}";
        }
    }

    public Object listarPorFornecedor(Request request, Response response) {
        try {
            int fornecedorId = Integer.parseInt(request.params(":id"));

            List<Avaliacao> lista = dao.listarPorFornecedor(fornecedorId);

            response.type("application/json");
            return gson.toJson(lista);

        } catch (Exception e) {
            e.printStackTrace();
            response.status(500);
            response.type("application/json");
            return "{\"erro\":\"Erro ao listar avaliações\"}";
        }
    }

    public Object buscarNotaFornecedor(Request request, Response response) {
        try {
            int fornecedorId = Integer.parseInt(request.params(":id"));
            double nota = dao.buscarNotaFornecedor(fornecedorId);

            response.type("application/json");
            return "{\"nota\":" + nota + "}";

        } catch (Exception e) {
            e.printStackTrace();
            response.status(500);
            response.type("application/json");
            return "{\"erro\":\"Erro ao buscar nota\"}";
        }
    }
    
    
    public Object verificarPedido(
    		Request request,
    		Response response
    		){

    		try{

    		int pedidoId =
    		Integer.parseInt(
    		request.params(":id")
    		);

    		boolean existe =
    		dao.pedidoJaAvaliado(
    		pedidoId
    		);

    		response.type(
    		"application/json"
    		);

    		return
    		"{\"avaliado\":"
    		+
    		existe
    		+
    		"}";

    		}catch(Exception e){

    		response.status(500);

    		return
    		"{\"avaliado\":false}";

    		}

    		}
    
    public Object mediaFornecedor(
    	    Request req,
    	    Response res
    	) {

    	    res.type("application/json");

    	    int fornecedorId =
    	        Integer.parseInt(
    	            req.params(":id")
    	        );

    	    double media =
    	        dao.mediaFornecedor(
    	            fornecedorId
    	        );

    	    return
    	        "{ \"media\": " +
    	        media +
    	        " }";
    	}
}
