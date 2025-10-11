package org.example;

public class Addition extends MathOperation{
    public Addition(double operandA, double opernadB) {
        super(operandA, opernadB);
    }
    @Override
    public double doOperation() throws IllegalArgumentException {
        return getOperandA() + getOperandB();
    }

}
