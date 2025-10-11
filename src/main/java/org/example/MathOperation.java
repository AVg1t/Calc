package org.example;

public abstract class MathOperation {
    protected double operandA;
    protected double operandB;
    public MathOperation(double operandA, double operandB) {
        setOperandA(operandA);
        setOperandB(operandB);
    }
    public void setOperandA( double value ) {
        this.operandA = value;
    }
    public void setOperandB( double value ) {
        this.operandB= value;
    }
    public double getOperandA() {
        return operandA;
    }
    public double getOperandB() {
        return operandB;
    }
    public abstract double doOperation( ) throws IllegalArgumentException;
}
