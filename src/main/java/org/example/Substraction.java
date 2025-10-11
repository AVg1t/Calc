package org.example;

public class Substraction extends MathOperation{
    public Substraction(double operandA, double operandB) {
        super(operandA, operandB);
    }

    @Override
    public double doOperation() throws IllegalArgumentException {
        return getOperandA() - getOperandB();
    }
}
