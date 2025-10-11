package org.example;

public class Multiplication extends MathOperation{
    public Multiplication(double operandA, double operandB) {
        super(operandA, operandB);
    }

    @Override
    public double doOperation() throws IllegalArgumentException {
        return getOperandA() * getOperandB();
    }
}
