package br.com.refood.service;

import br.com.refood.dao.ProdutoDao;
import br.com.refood.model.Produto;
import com.google.gson.Gson;
import spark.Request;
import spark.Response;
import br.com.refood.service.ImagemIAService;

import javax.servlet.MultipartConfigElement;
import javax.servlet.http.Part;
import java.nio.file.*;

public class ProdutoService {

    private ProdutoDao dao = new ProdutoDao();
    private Gson gson = new Gson();

    public Object cadastrar(Request request, Response response) {

        try {
            request.attribute(
                "org.eclipse.jetty.multipartConfig",
                new MultipartConfigElement("temp")
            );

            Produto p = new Produto();
            p.setNome(request.queryParams("nome"));
            p.setDescricao(request.queryParams("descricao"));

            // 🔹 OPÇÃO ESCOLHIDA
            String tipoImagem = request.queryParams("tipoImagem");

            String nomeFoto = "produto_padrao.png";

          
            if ("upload".equals(tipoImagem)) {

                Part arquivo = request.raw().getPart("foto");

                if (arquivo != null && arquivo.getSize() > 0) {
                    nomeFoto = System.currentTimeMillis() + "_" + arquivo.getSubmittedFileName();

                    Path pasta = Paths.get("uploads/imagens");
                    Files.createDirectories(pasta);

                    Files.copy(
                        arquivo.getInputStream(),
                        pasta.resolve(nomeFoto),
                        StandardCopyOption.REPLACE_EXISTING
                    );
                }
            }

            if ("gerar".equals(tipoImagem)) {

                nomeFoto =
                    request.queryParams("arquivoGerado");
            }

            p.setFoto(nomeFoto);

            boolean ok = dao.inserir(p);

            response.status(ok ? 201 : 500);
            return ok ? "Produto cadastrado" : "Erro ao cadastrar";

        } catch (Exception e) {
            e.printStackTrace();
            response.status(500);
            return "Erro interno";
        }
    }

    public Object listar() {
        return gson.toJson(dao.listar());
    }
}