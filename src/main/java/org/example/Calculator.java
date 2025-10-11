package org.example;

import java.util.Scanner;

public class Calculator {
    //  основная функция работы калькулятора
    public void run() {
//      вызов справки
        info();
//      создание объекта ввода и строки
        Scanner scanner = new Scanner(System.in);
        String userInput = "";
//      в цикле, пока пользователь не введет exit, обрабатываем ввод пользователя
        do {
//          если строка ввода непустая, обрабатываем
            if (!userInput.isEmpty()) {
//              если пользователь ввел ? , выводим справку
                if (userInput.equals("?")) {
                    info();
//              иначе считаем
                } else {
                    try {
//                      считаем выражение и выводим результат
                        double result = calculate(userInput);
                        System.out.println(userInput.trim() + " = " + result);
                        System.out.println("Введите следующее выражение:");
//                  если была ошибка, выводим
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
//
                }
            } else {
                System.out.println("Введите выражение:");
            }
//          запрашиваем ввод
            userInput = scanner.nextLine().trim().replaceAll("\\s+", " ");
//      если введен exit, на выход
        } while (!userInput.equals("exit"));
//
        System.out.println("Калькулятор закончил работу");
    }

    private void info() {
        System.out.println("Я Калькулятор v2 и вот что я умею:");
        System.out.println("- складывать числа в формтае a + b;");
        System.out.println("- вычитать в формтае a - b");
        System.out.println("- умножать в формтае a * b;");
        System.out.println("- делить в формтае a / b;");
        System.out.println("(введите ? для повтора справки)");
        System.out.println("(введите exit для заверешения работы Калькулятора v2)");
        System.out.println();
    }

    private double calculate(String userInput) throws IllegalArgumentException {
//      factory class
        MathOperationFactory operationFactory = new MathOperationFactory(userInput.trim());
//      считаем
        return operationFactory.get().doOperation();
//
    }
}
