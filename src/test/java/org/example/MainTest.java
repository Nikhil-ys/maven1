package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testAdd() {
        Main app = new Main();
        assertEquals(8, app.add(5, 3));
    }

    @Test
    public void testMultiply() {
        Main app = new Main();
        assertEquals(15, app.multiply(5, 3));
    }
}