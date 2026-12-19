package com.example.shoppingcart;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;

public class ShoppingCartApplication {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(8070), 0);

        server.createContext("/", exchange -> {

            String response = "Welcome to Shopping Cart Application - CI/CD Updated Successfully!";

            exchange.sendResponseHeaders(200, response.length());

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        });

        server.start();

        System.out.println("Shopping Cart is running on port 8070");
    }
}
