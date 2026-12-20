
package com.example.shoppingcart;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.Headers;

import java.io.ByteArrayOutputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;

import static org.mockito.Mockito.*;

class ShoppingCartApplicationTest {

    @Test
    void applicationClassShouldExist() {
        assertNotNull(ShoppingCartApplication.class);
    }

    @Test
    void applicationShouldHaveMainMethod() throws Exception {
        assertNotNull(
            ShoppingCartApplication.class.getMethod("main", String[].class)
        );
    }

    @Test
    void mainMethodShouldBeStatic() throws Exception {
        Method method = ShoppingCartApplication.class
                .getMethod("main", String[].class);

        assertTrue(Modifier.isStatic(method.getModifiers()));
    }

    @Test
    void sendMethodShouldReturnResponse() throws Exception {
        HttpExchange exchange = mock(HttpExchange.class);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Headers headers = new Headers();

        when(exchange.getResponseBody()).thenReturn(output);
        when(exchange.getResponseHeaders()).thenReturn(headers);

        Method method = ShoppingCartApplication.class.getDeclaredMethod(
            "send",
            HttpExchange.class,
            int.class,
            String.class,
            String.class
        );

        method.setAccessible(true);

        method.invoke(
            null,
            exchange,
            200,
            "text/plain; charset=UTF-8",
            "Test Successful"
        );

        verify(exchange).sendResponseHeaders(200, 15);

        assertEquals(
            "Test Successful",
            output.toString(StandardCharsets.UTF_8)
        );

        assertEquals(
            "text/plain; charset=UTF-8",
            headers.getFirst("Content-Type")
        );
    }
}

    

    

       
            
            
