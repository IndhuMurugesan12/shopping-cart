       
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
                + "<html><head><title>Shopping Cart</title>"
                + "<meta name='viewport' content='width=device-width, initial-scale=1'>"
                + "<style>"
                + "body{font-family:Arial,sans-serif;margin:0;background:#f4f6f9;color:#222}"
                + "header{background:#172b4d;color:white;padding:22px;text-align:center}"
                + ".container{padding:25px;max-width:1100px;margin:auto}"
                + ".products{display:grid;grid-template-columns:repeat(auto-fit,minmax(210px,1fr));gap:20px}"
                + ".card{background:white;padding:15px;border-radius:10px;text-align:center;box-shadow:0 2px 8px #ddd}"
                + ".card img{width:100%;height:170px;object-fit:contain;border-radius:8px}"
                + "button{background:#1769aa;color:white;border:0;padding:11px 18px;cursor:pointer;border-radius:5px}"
                + "button:hover{background:#0d4778}"
                + ".price{font-size:20px;font-weight:bold;color:#16834a}"
                + ".api{background:white;padding:20px;margin-top:25px;border-radius:8px}"
                + "pre{background:#eef1f5;padding:15px;white-space:pre-wrap;overflow-wrap:anywhere}"
                + "</style></head><body>"

                + "<header>"
                + "<h1>My Shopping Cart</h1>"
                + "<p>Welcome! Find your favourite products.</p>"
                + "<h3>Cart Items: <span id='count'>0</span></h3>"
                + "</header>"

                + "<div class='container'>"
                + "<h2>Our Products</h2>"
                + "<div class='products'>"

                + "<div class='card'>"
                + "<img src='https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=500' alt='Laptop'>"
                + "<h3>Laptop</h3>"
                + "<p class='price'>Rs. 45,000</p>"
                + "<button onclick='addCart()'>Add to Cart</button>"
                + "</div>"

                + "<div class='card'>"
                + "<img src='https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=500' alt='Mobile'>"
                + "<h3>Mobile</h3>"
                + "<p class='price'>Rs. 15,000</p>"
                + "<button onclick='addCart()'>Add to Cart</button>"
                + "</div>"

                + "<div class='card'>"
                + "<img src='https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500' alt='Headphones'>"
                + "<h3>Headphones</h3>"
                + "<p class='price'>Rs. 2,000</p>"
                + "<button onclick='addCart()'>Add to Cart</button>"
                + "</div>"

                + "<div class='card'>"
                + "<img src='https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=500' alt='Keyboard'>"
                + "<h3>Keyboard</h3>"
                + "<p class='price'>Rs. 1,500</p>"
                + "<button onclick='addCart()'>Add to Cart</button>"
                + "</div>"

                + "<div class='card'>"
                + "<img src='https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500' alt='Smartwatch'>"
                + "<h3>Smartwatch</h3>"
                + "<p class='price'>Rs. 3,000</p>"
                + "<button onclick='addCart()'>Add to Cart</button>"
                + "</div>"

                + "</div>"

                + "<div class='api'>"
                + "<h2>API Explorer</h2>"
                + "<button onclick='testAPI(\"/api/health\")'>Test Health API</button> "
                + "<button onclick='testAPI(\"/api/products\")'>View Products API</button> "
                + "<button onclick='testAPI(\"/api/cart\")'>View Cart API</button>"
                + "<pre id='response'>Click a button to test an API.</pre>"
                + "</div>"

                + "</div>"

                + "<script>"
                + "let count=0;"
                + "function addCart(){"
                + "count++;"
                + "document.getElementById('count').textContent=count;"
                + "}"
                + "async function testAPI(path){"
                + "try{"
                + "const r=await fetch(path);"
                + "document.getElementById('response').textContent=JSON.stringify(await r.json(),null,2);"
                + "}catch(e){"
                + "document.getElementById('response').textContent=e.toString();"
                + "}"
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

        System.out.println("Shopping Cart running on port 8070");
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
       
                

       
            
                
   

       
            
