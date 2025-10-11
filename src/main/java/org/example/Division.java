package org.example;

public class Division extends MathOperation {
    public Division(double operandA, double operandB) {
        super(operandA, operandB);
    }

    @Override
    public double doOperation() throws IllegalArgumentException {
        if (getOperandB() == 0) {
            throw new IllegalArgumentException("Ошибка: деление на 0! Введите еще раз:");
        } else {
            return getOperandA() / getOperandB();
        }
    }
}
