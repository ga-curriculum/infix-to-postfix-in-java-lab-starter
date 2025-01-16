package org.example;

import java.util.Stack;

public class InfixToPostfix {

    /**
     * Converts the given infix expression to a postfix expression.
     * @param infix The input infix expression.
     * @return The postfix expression as a String.
     */
    public String infixToPostfix(String infix) {
        // TODO: Implement the logic for converting infix to postfix
        return ""; // Replace with the final postfix expression
    }

    public static void main(String[] args) {
        InfixToPostfix converter = new InfixToPostfix();
        String infixExpression = "A + B * C";
        String postfixExpression = converter.infixToPostfix(infixExpression);
        System.out.println("Postfix Expression: " + postfixExpression);
    }
}
