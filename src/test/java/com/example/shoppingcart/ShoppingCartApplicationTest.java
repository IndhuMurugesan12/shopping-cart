package com.example.shoppingcart;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
        assertTrue(
            java.lang.reflect.Modifier.isStatic(
                ShoppingCartApplication.class
                    .getMethod("main", String[].class)
                    .getModifiers()
            )
        );
    }
}
