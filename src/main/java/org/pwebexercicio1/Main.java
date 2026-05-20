package org.pwebexercicio1;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpServer;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.URL;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        // Cria servidor HTTP na porta 8080
        HttpServer servidor = HttpServer.create(new InetSocketAddress(8080), 0);

        // =========================
        // ROTA /products
        // =========================
        servidor.createContext("/products", exchange -> {

            String resposta;

            try {
                // Faz requisição GET para a API externa
                URL url = new URL("https://dummyjson.com/products");
                HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
                conexao.setRequestMethod("GET");

                InputStream input = conexao.getInputStream();

                // Lê toda resposta JSON
                Scanner scanner = new Scanner(input).useDelimiter("\\A");
                String jsonApi = scanner.hasNext() ? scanner.next() : "";
                scanner.close();
                conexao.disconnect();

                // Converte para JSON com Jackson
                ObjectMapper mapper = new ObjectMapper();
                JsonNode rootNode = mapper.readTree(jsonApi);

                // Pega somente o array "products"
                JsonNode produtosNode = rootNode.get("products");

                // Converte de volta para string JSON para enviar no endpoint
                // Exercício 1 - parte 1 (Exibir todo o conteúdo)
                // resposta = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(produtosNode);

                // Exercício 1 - parte 2 (Exibir apenas algumas informações)
                ArrayNode novoArray = mapper.createArrayNode();

                for (JsonNode produto : produtosNode) {

                    ObjectNode novoProduto = mapper.createObjectNode();

                    novoProduto.put("title", produto.get("title").asText());
                    novoProduto.put("price", produto.get("price").asDouble());
                    novoProduto.put("category", produto.get("category").asText());

                    novoArray.add(novoProduto);
                }

// Converte para JSON formatado
                resposta = mapper.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(novoArray);

            } catch (Exception e) {
                e.printStackTrace();
                resposta = "{\"error\":\"Não foi possível buscar produtos\"}";
            }

            // Define tipo da resposta como JSON
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, resposta.getBytes().length);

            OutputStream output = exchange.getResponseBody();
            output.write(resposta.getBytes());
            output.close();
        });

        servidor.start();

        System.out.println("Servidor rodando em http://localhost:8080/products");
    }
}
