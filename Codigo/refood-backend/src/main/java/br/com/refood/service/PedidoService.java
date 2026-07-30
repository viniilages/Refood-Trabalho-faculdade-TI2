package br.com.refood.service;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import br.com.refood.dao.OfertaProdutoDao;
import br.com.refood.dao.PedidoDAO;
import br.com.refood.model.Pedido;

import spark.Request;
import spark.Response;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PedidoService {

    private PedidoDAO pedidoDAO = new PedidoDAO();
    private Gson gson = new GsonBuilder().serializeNulls().create();

    // ======================
    // CRIAR PEDIDO
    // ======================
    public Object insert(Request req, Response res) {
        try {
            System.out.println("BODY: " + req.body());

            JsonObject body = JsonParser.parseString(req.body()).getAsJsonObject();

            int usuarioId       = body.get("usuario_id").getAsInt();
            int ofertaProdutoId = body.get("oferta_produto_id").getAsInt();
            int quantidade      = body.get("quantidade").getAsInt();
            double valor        = body.get("valor").getAsDouble();
            String dataStr      = body.has("data") ? body.get("data").getAsString() : null;
            String horarioStr   = body.has("horario") ? body.get("horario").getAsString() : null;

            String codigo = String.valueOf(System.currentTimeMillis() % 1_000_000);

            Pedido pedido = new Pedido(
                usuarioId, ofertaProdutoId,
                quantidade, valor, "PENDENTE", codigo
            );

            pedido.setData(dataStr);
            pedido.setHorario(horarioStr);

            OfertaProdutoDao ofertaProdutoDao =
            	    new OfertaProdutoDao();

            	// 1️⃣ tenta baixar o estoque
            	boolean estoqueOk =
            	    ofertaProdutoDao.diminuirQuantidade(
            	        ofertaProdutoId,
            	        quantidade
            	    );

            	if (!estoqueOk) {
            	    res.status(400);
            	    return "{\"erro\":\"Estoque insuficiente\"}";
            	}

            	// 2️⃣ só cria o pedido se baixou estoque
            	pedidoDAO.insert(pedido);

            res.status(201);
            res.type("application/json");
            return "{\"msg\":\"Pedido criado com sucesso\",\"codigo\":" + codigo + "}";

        } catch (Exception e) {
            e.printStackTrace();
            res.status(500);
            return "{\"erro\":\"Erro ao criar pedido\"}";
        }
    }

    // ======================
    // GET POR ID
    // ======================
    public Object get(Request req, Response res) {
        try {
            int id = Integer.parseInt(req.params(":id"));
            Pedido p = pedidoDAO.get(id);

            if (p == null) {
                res.status(404);
                return "{\"erro\":\"Pedido não encontrado\"}";
            }

            res.type("application/json");
            return gson.toJson(p);

        } catch (Exception e) {
            e.printStackTrace();
            res.status(500);
            return "{\"erro\":\"Erro ao buscar pedido\"}";
        }
    }

    // ======================
    // LISTAR TODOS
    // ======================
    public Object getAll(Request req, Response res) {
        try {
            List<Pedido> lista = pedidoDAO.listar();
            res.type("application/json");
            return gson.toJson(lista);

        } catch (Exception e) {
            e.printStackTrace();
            res.status(500);
            return "{\"erro\":\"Erro ao listar pedidos\"}";
        }
    }

    // ======================
    // LISTAR POR USUÁRIO
    // ======================
    public Object listarPorUsuario(Request req, Response res) {
        try {
            int usuarioId = Integer.parseInt(req.params(":id"));
            List<Pedido> lista = pedidoDAO.listarPorUsuario(usuarioId);

            res.type("application/json");
            return gson.toJson(lista);

        } catch (Exception e) {
            e.printStackTrace();
            res.status(500);
            return "{\"erro\":\"Erro ao listar pedidos do usuário\"}";
        }
    }

    // ======================
    // LISTAR POR FORNECEDOR
    // ======================
    public Object listarPorFornecedor(Request req, Response res) {
        try {
            int fornecedorId = Integer.parseInt(req.params(":id"));
            List<Pedido> lista = pedidoDAO.listarPorFornecedor(fornecedorId);

            res.type("application/json");
            return gson.toJson(lista);

        } catch (Exception e) {
            e.printStackTrace();
            res.status(500);
            return "{\"erro\":\"Erro ao listar pedidos do fornecedor\"}";
        }
    }

    // ======================
    // CANCELAR PEDIDO
    // ======================
    public Object update(Request req, Response res) {
        try {

            int id = Integer.parseInt(req.params(":id"));
            Pedido p = pedidoDAO.get(id);

            if (p == null) {
                res.status(404);
                return "{\"erro\":\"Pedido não encontrado\"}";
            }

            if ("RETIRADO".equals(p.getStatus())) {
                res.status(400);
                return "{\"erro\":\"Pedido já foi retirado\"}";
            }

            if ("CANCELADO".equals(p.getStatus())) {
                res.status(400);
                return "{\"erro\":\"Pedido já foi cancelado\"}";
            }

            OfertaProdutoDao ofertaProdutoDao =
                new OfertaProdutoDao();

            ofertaProdutoDao.devolverQuantidade(
                p.getOfertaProdutoId(),
                p.getQuantidade()
            );

            p.setStatus("CANCELADO");

            pedidoDAO.update(p);

            return "{\"msg\":\"Pedido cancelado com sucesso\"}";

        } catch (Exception e) {
            e.printStackTrace();
            return "{\"erro\":\"Erro ao cancelar pedido\"}";
        }
    }
    // ======================
    // CONFIRMAR RETIRADA
    // ======================
    public Object retirar(Request req, Response res) {
        try {
            int id = Integer.parseInt(req.params(":id"));
            Pedido p = pedidoDAO.get(id);

            if (p == null) {
                res.status(404);
                return "{\"erro\":\"Pedido não encontrado\"}";
            }

            if ("CANCELADO".equals(p.getStatus())) {
                res.status(400);
                return "{\"erro\":\"Pedido já foi cancelado\"}";
            }

            if ("RETIRADO".equals(p.getStatus())) {
                res.status(400);
                return "{\"erro\":\"Pedido já foi retirado\"}";
            }

            boolean ok = pedidoDAO.retirar(id);

            res.type("application/json");
            return ok
                ? "{\"msg\":\"Retirada confirmada com sucesso\"}"
                : "{\"erro\":\"Erro ao confirmar retirada\"}";

        } catch (Exception e) {
            e.printStackTrace();
            res.status(500);
            return "{\"erro\":\"Erro ao confirmar retirada\"}";
        }
    }

    // ======================
    // DELETAR
    // ======================
    public Object delete(Request req, Response res) {
        try {
            int id = Integer.parseInt(req.params(":id"));
            pedidoDAO.delete(id);

            res.type("application/json");
            return "{\"msg\":\"Pedido deletado\"}";

        } catch (Exception e) {
            e.printStackTrace();
            res.status(500);
            return "{\"erro\":\"Erro ao deletar pedido\"}";
        }
    }
    
    
    
    public void verificarPedidosExpirados() {

        List<Pedido> pedidos =
            pedidoDAO.listarPendentes();

        OfertaProdutoDao ofertaProdutoDao =
            new OfertaProdutoDao();

        LocalDateTime agora =
            LocalDateTime.now();

        for(Pedido pedido : pedidos) {

            LocalDate data =
                LocalDate.parse(pedido.getData());

            LocalTime horario =
                LocalTime.parse(pedido.getHorario());

            LocalDateTime limite =
                LocalDateTime.of(data, horario);

            limite =
                limite.plusHours(
                    pedido.getHorarioLimite()
                );

            if(pedido.getHorarioFim() != null &&
               !pedido.getHorarioFim().isEmpty()) {

                LocalTime fechamento =
                    LocalTime.parse(
                        pedido.getHorarioFim()
                    );

                LocalDateTime horarioFechamento =
                    LocalDateTime.of(
                        data,
                        fechamento
                    );

                if(limite.isAfter(horarioFechamento)) {
                    limite = horarioFechamento;
                }
            }

            if(agora.isAfter(limite)) {

                ofertaProdutoDao.devolverQuantidade(
                    pedido.getOfertaProdutoId(),
                    pedido.getQuantidade()
                );

                pedido.setStatus("CANCELADO");

                pedidoDAO.update(pedido);

                System.out.println(
                    "Pedido expirado: " +
                    pedido.getID()
                );
            }
        }
    }
    
    public Object pedidoJaAvaliado(
    		Request req,
    		Response res
    		){

    		res.type("application/json");

    		int pedidoId =
    		Integer.parseInt(
    		req.params(":id")
    		);

    		boolean avaliado =
    		pedidoDAO.pedidoJaAvaliado(
    		pedidoId
    		);

    		return
    		"{\"avaliado\":"
    		+
    		avaliado
    		+
    		"}";

    		}
}