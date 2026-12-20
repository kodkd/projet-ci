package com.exemple.ci;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void additionDoitRetournerLaSomme() {
        assertEquals(6, new App().addition(2, 3));
    }
}
