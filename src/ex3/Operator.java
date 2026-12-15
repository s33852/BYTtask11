package ex3;

import java.util.function.IntBinaryOperator;

public enum Operator {
    ADD('+', (a, b) -> a + b),
    SUBTRACT('-', (a, b) -> a - b),
    MULTIPLY('*', (a, b) -> a * b),
    DIVIDE('/', (a, b) -> a / b);

    private final char symbol;
    private final IntBinaryOperator operation;

    Operator(char symbol, IntBinaryOperator operation) {
        this.symbol = symbol;
        this.operation = operation;
    }

    public int apply(int left, int right) {
        return operation.applyAsInt(left, right);
    }

    public static Operator fromSymbol(char symbol) {
        for (Operator operator : values()) {
            if (operator.symbol == symbol) {
                return operator;
            }
        }
        throw new IllegalStateException();
    }
}