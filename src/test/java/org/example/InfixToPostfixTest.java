package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InfixToPostfixTest {

    @Test
    void testBasicExpressions() {
        InfixToPostfix converter = new InfixToPostfix();
        assertEquals("ABC*+", converter.infixToPostfix("A + B * C"));
        assertEquals("ABC+*", converter.infixToPostfix("A * (B + C)"));
        assertEquals("ABC*DE-/+", converter.infixToPostfix("A + B * C / (D - E)"));
    }

    @Test
    void testParenthesesHandling() {
        InfixToPostfix converter = new InfixToPostfix();
        assertEquals("AB+C*", converter.infixToPostfix("(A + B) * C"));
        assertEquals("ABC/-", converter.infixToPostfix("A / (B - C)"));
    }

    @Test
    void testSingleOperand() {
        InfixToPostfix converter = new InfixToPostfix();
        assertEquals("A", converter.infixToPostfix("A"));
    }
}
