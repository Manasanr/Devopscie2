package com.example.Devopscie2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testAddition() {
        assertEquals(30, 20 + 10);
    }

    @Test
    void testSubtraction() {
        assertEquals(10, 20 - 10);
    }

    @Test
    void testMultiplication() {
        assertEquals(200, 20 * 10);
    }

    @Test
    void testDivision() {
        assertEquals(2, 20 / 10);
    }
}