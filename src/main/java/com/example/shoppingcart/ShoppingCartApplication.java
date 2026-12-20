
package com.example.shoppingcart;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.net.InetSocketAddress;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class ShoppingCartApplication {

    public static void main(String[] args) throws Exception {
        HttpServer server = createServer(8070);
        server.start();
        System.out.println("Shopping Cart running on port 8070");
    }

    static HttpServer createServer(int port) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(port), 0);

        // Home page
        server.createContext("/", exchange -> {
            String html = "<!DOCTYPE html>"
                + "<html><head><title>Shopping Cart</title>"
                + "<meta name='viewport' content='width=device-width, initial-scale=1'>"
                + "</head><body>"
                + "<h1>My Shopping Cart</h1>"
                + "<p>Welcome to Shopping Cart Application</p>"
                + "</body></html>";

            send(exchange, 200, "text/html; charset=UTF-8", html);
        });

        // Health API
        server.createContext("/api/health", exchange ->
            send(exchange, 200, "application/json; charset=UTF-8",
                "{\"status\":\"UP\",\"application\":\"Shopping Cart\"}"));

        // Products API
        server.createContext("/api/products", exchange ->
            send(exchange, 200, "application/json; charset=UTF-8",
                "[{\"name\":\"Laptop\",\"price\":45000},"
                + "{\"name\":\"Mobile\",\"price\":15000},"
                + "{\"name\":\"Headphones\",\"price\":2000},"
                + "{\"name\":\"Keyboard\",\"price\":1500},"
                + "{\"name\":\"Smartwatch\",\"price\":3000}]"));

        // Cart API
        server.createContext("/api/cart", exchange ->
            send(exchange, 200, "application/json; charset=UTF-8",
                "{\"cartId\":101,\"items\":2,\"status\":\"Active\"}"));

        return server;
    }

    private static void send(
        HttpExchange exchange,
        int status,
        String contentType,
        String response
    ) throws java.io.IOException {

        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, bytes.length);

        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}                
                

       
            
                
   

       
            
