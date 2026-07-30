package br.com.refood.app;

import static spark.Spark.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import javax.servlet.MultipartConfigElement;

import br.com.refood.service.UsuarioService;
import br.com.refood.service.AvaliacaoService;
import br.com.refood.service.EstabelecimentoService;
import br.com.refood.service.ImagemIAService;
import br.com.refood.service.OfertaService;
import br.com.refood.service.PedidoService;
import br.com.refood.service.ProdutoService;

public class App {

    private static UsuarioService usuarioService = new UsuarioService();
    private static ProdutoService produtoService = new ProdutoService();
    private static EstabelecimentoService estabelecimentoService = new EstabelecimentoService();
    private static OfertaService ofertaService = new OfertaService();
    private static PedidoService pedidoService = new PedidoService();
    private static AvaliacaoService avaliacaoService = new AvaliacaoService();

    public static void main(String[] args) {

        port(4567);

        staticFiles.location("/public");
        staticFiles.externalLocation("uploads");

       
        post("/usuarios", (req, res) -> {
            req.attribute("org.eclipse.jetty.multipartConfig",
                    new MultipartConfigElement("temp"));
            return usuarioService.cadastrar(req, res);
        });

        get("/usuarios", (req, res) -> {
            res.type("application/json");
            return usuarioService.listar();
        });

        put("/usuarios/:id", (req, res) -> {
            req.attribute("org.eclipse.jetty.multipartConfig",
                    new MultipartConfigElement("temp"));
            return usuarioService.atualizar(req, res);
        });

        post("/login", (req, res) ->
                usuarioService.login(req, res)
        );


        post("/estabelecimentos", (req, res) -> {
            req.attribute("org.eclipse.jetty.multipartConfig",
                    new MultipartConfigElement("temp"));
            return estabelecimentoService.cadastrar(req, res);
        });

        post("/estabelecimentos/login", (req, res) -> {
            req.attribute("org.eclipse.jetty.multipartConfig",
                    new MultipartConfigElement("temp"));
            return estabelecimentoService.login(req, res);
        });

        get("/estabelecimentos", (req, res) ->
                estabelecimentoService.listar(req, res)
        );

        get("/estabelecimentos/:id", (req, res) ->
                estabelecimentoService.buscarPorId(req, res)
        );


        post("/produtos", (req, res) ->
                produtoService.cadastrar(req, res)
        );

        get("/produtos", (req, res) -> {
            res.type("application/json");
            return produtoService.listar();
        });

        
        post("/oferta", (req, res) -> {
            req.attribute("org.eclipse.jetty.multipartConfig",
                    new MultipartConfigElement("temp"));
            return ofertaService.cadastrar(req, res);
        });

        get("/oferta", (req, res) ->
                ofertaService.listar(req, res)
        );

        put("/oferta/:id", ofertaService::atualizar);

        delete("/oferta/:id", ofertaService::deletar);

        get("/oferta-produtos/:id", (req, res) ->
                ofertaService.listarProdutosOferta(req, res)
        );

        get("/oferta/relacoes", (req, res) ->
                ofertaService.listarProdutoOferta(req, res)
        );


        post("/pedidos", (req, res) ->
                pedidoService.insert(req, res)
        );

        get("/pedidos", (req, res) ->
                pedidoService.getAll(req, res)
        );

        get("/usuario/:id/pedidos", (req, res) ->
                pedidoService.listarPorUsuario(req, res)
        );

        get("/fornecedor/:id/pedidos", (req, res) ->
                pedidoService.listarPorFornecedor(req, res)
        );

        put("/pedidos/:id/retirar", (req, res) ->
                pedidoService.retirar(req, res)
        );

        put("/pedidos/:id", (req, res) ->
                pedidoService.update(req, res)
        );

        get("/pedidos/:id", (req, res) ->
                pedidoService.get(req, res)
        );

        delete("/pedidos/:id", (req, res) ->
                pedidoService.delete(req, res)
        );
        
        put(
        	    "/pedido/:id/cancelar",
        	    pedidoService::update
        	);
        
        put("/estabelecimentos/:id", (req, res) -> {
            req.attribute(
                "org.eclipse.jetty.multipartConfig",
                new MultipartConfigElement("temp")
            );

            return estabelecimentoService.atualizar(req, res);
        });
        
        post("/gerar-imagem", (req, res) -> {
            try {

                String prompt = req.queryParams("prompt");

                String arquivo =
                    ImagemIAService.gerarImagem(prompt);

                res.type("application/json");

                return "{\"arquivo\":\"" + arquivo + "\"}";

            } catch (Exception e) {

                e.printStackTrace();

                res.status(500);

                return "{\"erro\":\"Falha ao gerar imagem\"}";
            }
        });
        
        get("/imagens/:nome", (req, res) -> {

            String nome = req.params(":nome");

            Path caminho =
                Paths.get("uploads/imagens", nome);

            if (!Files.exists(caminho)) {
                res.status(404);
                return "";
            }

            res.type("image/png");

            return Files.readAllBytes(caminho);
        });
        


     post("/avaliacao",
         avaliacaoService::cadastrar
     );

     get(
     "/avaliacao/fornecedor/:id",
     avaliacaoService::listarPorFornecedor
     );

     get(
     "/avaliacao/nota/:id",
     avaliacaoService::buscarNotaFornecedor
     );
     
     get(
    		 "/avaliacao/pedido/:id",
    		 avaliacaoService::verificarPedido
    		 );
     


 get("/avaliacao/pedido/:id", (req, res) ->
     pedidoService.pedidoJaAvaliado(req, res)
 );
 
 get(
		 "/avaliacao/media/:id",
		 avaliacaoService::mediaFornecedor
		 );
    }
}