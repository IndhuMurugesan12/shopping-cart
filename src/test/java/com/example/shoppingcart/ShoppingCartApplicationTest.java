
package com.example.shoppingcart;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.lang.management.ManagementFactory;
import java.util.List;

class ShoppingCartApplicationTest {

    private static Process serverProcess;

    @BeforeAll
    static void startServer() throws Exception {

        String java = Paths.get(
            System.getProperty("java.home"),
            "bin",
            "java"
        ).toString();

        String mainPath = ShoppingCartApplication.class
            .getProtectionDomain()
            .getCodeSource()
            .getLocation()
            .toURI().getPath();

        String testPath = ShoppingCartApplicationTest.class
            .getProtectionDomain()
            .getCodeSource()
            .getLocation()
            .toURI().getPath();

        String classPath = testPath + File.pathSeparator + mainPath;

        List<String> arguments =
            ManagementFactory.getRuntimeMXBean().getInputArguments();

        String jacocoAgent = arguments.stream()
            .filter(arg -> arg.startsWith("-javaagent:")
                && arg.contains("org.jacoco.agent"))
            .findFirst()
            .orElseThrow(() ->
                new IllegalStateException("JaCoCo agent not found")
            );

        serverProcess = new ProcessBuilder(
            java,
            jacocoAgent,
            "-cp",
            classPath,
            "com.example.shoppingcart.ShoppingCartApplicationTest$ServerLauncher"
        )
        .redirectErrorStream(true)
        .redirectOutput(ProcessBuilder.Redirect.DISCARD)
        .start();

        boolean ready = false;

        for (int i = 0; i < 30; i++) {
            try {
                HttpURLConnection connection =
                    (HttpURLConnection) new URL(
                        "http://localhost:8070/api/health"
                    ).openConnection();

                connection.setConnectTimeout(500);
                connection.setReadTimeout(500);

                if (connection.getResponseCode() == 200) {
                    ready = true;
                    connection.disconnect();
                    break;
                }

                connection.disconnect();

            } catch (Exception e) {
                Thread.sleep(500);
            }
        }

        assertTrue(ready, "Application server did not start");
    }

    @AfterAll
    static void stopServer() throws Exception {

        if (serverProcess != null) {
            serverProcess.destroy();

            if (!serverProcess.waitFor(10,
                    java.util.concurrent.TimeUnit.SECONDS)) {
                serverProcess.destroyForcibly();
                serverProcess.waitFor();
            }
        }
    }

    private String getResponse(String path) throws Exception {

        HttpURLConnection connection =
            (HttpURLConnection) new URL(
                "http://localhost:8070" + path
            ).openConnection();

        connection.setConnectTimeout(3000);
        connection.setReadTimeout(3000);

        assertEquals(200, connection.getResponseCode());

        try (InputStream input = connection.getInputStream()) {
            return new String(
                input.readAllBytes(),
                StandardCharsets.UTF_8
            );
        } finally {
            connection.disconnect();
        }
    }

    @Test
    void homepageShouldWork() throws Exception {
        String response = getResponse("/");
        assertTrue(response.contains("Shopping Cart"));
    }

    @Test
    void healthApiShouldWork() throws Exception {
        String response = getResponse("/api/health");
        assertTrue(response.contains("\"status\":\"UP\""));
    }

    @Test
    void productsApiShouldWork() throws Exception {
        String response = getResponse("/api/products");
        assertTrue(response.contains("Laptop"));
    }

    @Test
    void cartApiShouldWork() throws Exception {
        String response = getResponse("/api/cart");
        assertFalse(response.isEmpty());
    }

    public static class ServerLauncher {
        public static void main(String[] args) throws Exception {
            ShoppingCartApplication.main(args);
        }
    }
}

        

                    
       
           
           

    
    
    
    

    

       
            
            
