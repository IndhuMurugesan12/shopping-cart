
package com.example.shoppingcart;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.net.InetSocketAddress;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class ShoppingCartApplication {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(8070), 0);

        server.createContext("/", exchange -> {

            String html = "<!DOCTYPE html>"
                + "<html><head><title>Shopping Cart API Explorer</title>"
                + "<style>"
                + "body{font-family:Arial;margin:0;background:#f4f6f9;color:#222}"
                + "header{background:#172b4d;color:white;padding:22px}"
                + ".container{padding:25px}"
                + ".card{background:white;padding:20px;margin:15px 0;border-radius:8px}"
                + "button{background:#1769aa;color:white;border:0;padding:10px 18px;cursor:pointer;border-radius:4px}"
                + "pre{background:#eef1f5;padding:15px;white-space:pre-wrap}"
                + ".endpoint{color:#16834a;font-weight:bold}"
                + "</style></head><body>"
                + "<header><h2>Shopping Cart - API Explorer</h2>"
                + "<p>Explore and test application API endpoints</p></header>"
                + "<div class='container'>"
                + "<div class='card'><h3>Explorer</h3>"
                + "<p>Welcome to the Shopping Cart API Explorer.</p>"
                + "<p class='endpoint'>GET /api/health</p>"
                + "<p class='endpoint'>GET /api/products</p>"
                + "<p class='endpoint'>GET /api/cart</p></div>"
                + "<div class='card'><h3>Inspector</h3>"
                + "<button onclick='testAPI(\"/api/health\")'>Test Health API</button> "
                + "<button onclick='testAPI(\"/api/products\")'>View Products</button> "
                + "<button onclick='testAPI(\"/api/cart\")'>View Cart</button>"
                + "</div>"
                + "<div class='card'><h3>Request Headers</h3>"
                + "<pre id='request'>Click an API button to send a request.</pre></div>"
                + "<div class='card'><h3>Response Headers</h3>"
                + "<pre id='headers'>Waiting for response...</pre></div>"
                + "<div class='card'><h3>Response Body</h3>"
                + "<pre id='response'>Waiting for response...</pre></div>"
                + "</div>"
                + "<script>"
                + "async function testAPI(path){"
                + "document.getElementById('request').textContent='GET '+path;"
                + "try{const r=await fetch(path);"
                + "document.getElementById('headers').textContent='Status: '+r.status+'\\nContent-Type: '+r.headers.get('Content-Type');"
                + "document.getElementById('response').textContent=JSON.stringify(await r.json(),null,2);"
                + "}catch(e){document.getElementById('response').textContent=e.toString();}"
                + "}"
                + "</script></body></html>";

            send(exchange, 200, "text/html; charset=UTF-8", html);
        });

        server.createContext("/api/health", exchange ->
            send(exchange, 200, "application/json; charset=UTF-8",
                "{\"status\":\"UP\",\"application\":\"Shopping Cart\"}"));

       server.createContext("/api/products", exchange ->
    send(exchange, 200, "application/json; charset=UTF-8",
        "["
        + "{\"id\":1,\"name\":\"Laptop\",\"price\":45000},"
        + "{\"id\":2,\"name\":\"Mobile\",\"price\":15000},"
        + "{\"id\":3,\"name\":\"Headphones\",\"price\":2000},"
        + "{\"id\":4,\"name\":\"Keyboard\",\"price\":1500},"
        + "{\"id\":5,\"name\":\"Smartwatch\",\"price\":3000}"
        + "]"));
        server.createContext("/api/cart", exchange ->
            send(exchange, 200, "application/json; charset=UTF-8",
                "{\"cartId\":101,\"items\":2,\"status\":\"Active\"}"));

        server.start();

        System.out.println("Shopping Cart API Explorer running on port 8070");
    }

    private static void send(HttpExchange exchange, int status,
                         String contentType, String response)
                         throws java.io.IOException {

        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, bytes.length);

        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}

        
