package app.calculator;

public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0.0) {
            throw new ArithmeticException("Ділення на нуль неможливе. Перевірте другий операнд.");
        }
        return a / b;
    }

    public double sqrt(double a) throws InvalidInputException {
        // метод, який кидає виключення
        if (a < 0.0) {
            throw new InvalidInputException("Квадратний корінь з від'ємного числа не визначений для дійсних чисел: a = " + a);
        }
        return Math.sqrt(a);
    }
}
