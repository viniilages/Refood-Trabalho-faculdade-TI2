package br.com.refood.service;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ImagemIAService {

    private static final String API_KEY =
        "chave fica aqui";

    private static final String URL =
        "https://1553280-5034-resource.services.ai.azure.com/providers/blackforestlabs/v1/flux-2-pro?api-version=preview";

    public static String gerarImagem(String prompt)
            throws Exception {

        JsonObject body = new JsonObject();

        body.addProperty("prompt", prompt);
        body.addProperty("model", "FLUX.2-pro");
        body.addProperty("width", 1024);
        body.addProperty("height", 1024);
        body.addProperty("n", 1);

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request =
            HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .header(
                    "Authorization",
                    "Bearer " + API_KEY
                )
                .header(
                    "Content-Type",
                    "application/json"
                )
                .POST(
                    HttpRequest.BodyPublishers.ofString(
                        body.toString()
                    )
                )
                .build();

        HttpResponse<String> response =
        	    client.send(
        	        request,
        	        HttpResponse.BodyHandlers.ofString()
        	    );

        	String resposta = response.body();

        	System.out.println("STATUS: " + response.statusCode());
        	System.out.println("RESPOSTA:");
        	System.out.println(resposta);

        	JsonObject json =
        	    JsonParser.parseString(resposta)
        	              .getAsJsonObject();

        JsonArray data =
            json.getAsJsonArray("data");

        String base64 =
            data.get(0)
                .getAsJsonObject()
                .get("b64_json")
                .getAsString();

        byte[] imagem =
            Base64.getDecoder().decode(base64);

        Path pasta =
            Paths.get("uploads/imagens");

        Files.createDirectories(pasta);

        String nomeArquivo =
            System.currentTimeMillis()
            + "_gerada.png";

        Path destino =
            pasta.resolve(nomeArquivo);

        try (FileOutputStream fos =
                 new FileOutputStream(
                     destino.toFile())) {

            fos.write(imagem);
        }

        return nomeArquivo;
    }
}