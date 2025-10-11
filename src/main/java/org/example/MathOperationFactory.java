package org.example;

public class MathOperationFactory {
    private final String ADDITION = "+";
    private final String SUBSTRACTION = "-";
    private final String MULTIPLICATION = "*";
    private final String DIVISION = "/";
    private String expression;
    public MathOperation get() throws IllegalArgumentException {
//      сплитуем по пробелу элементы выраения в массив
        String[] expressionArr = getExpression().split(" ");
//      ожидаем только 3 элемента - 2 операнда и знак. если больше/меньше, ошибка
        double operandA = 0;
        double operandB = 0;
        String operation;
        if (expressionArr.length == 3) {
//          конвертируем всоответствующий формат и сохраняем
            operandA = convertStringToDouble(expressionArr[0]);
            operandB = convertStringToDouble(expressionArr[2]);
            operation = expressionArr[1];
//
        } else {
            throw new IllegalArgumentException("Ошибка: неверное выражение. Введите еще раз, например 1 + 2:");
        }
//
        switch (operation) {
//          сложение
            case ADDITION -> {
                return new Addition(operandA, operandB);
            }
//          вычитание
            case SUBSTRACTION -> {
                return new Substraction(operandA, operandB);
            }
//          умножение
            case MULTIPLICATION -> {
                return new Multiplication(operandA, operandB);
            }
//          деление
            case DIVISION -> {
                return new Division(operandA, operandB);
            }
//          неопознанная операция
            default ->
                    throw new IllegalArgumentException("Ошибка: не удалось определить математическую операцию '" + operation + "'. Введите еще раз, например 1 + 2:");
        }
    }

    public MathOperationFactory(String expression) throws IllegalArgumentException {
        if (!expression.isEmpty()) {
            setExpression(expression);
        } else {
            throw new IllegalArgumentException("Ошибка: пустой ввод. Введите еще раз, например 1 + 2:");
        }
    }
//  PRIVATE SECTION

    // конвертация строки в десятичное число с обработкой ошибки конвертации
    private double convertStringToDouble(String str) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ошибка: не удалось преобразовать '" + str + "' в число. Введите еще раз, например 1 + 2:");
        }
    }

    private void setExpression(String expression) {
        this.expression = expression;
    }

    private String getExpression() {
        return expression;
    }
}
