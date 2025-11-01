package app.calculator;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // англ. локаль, аби 12.5 розпізнавалось як double. бо на деяких системах кома/крапка у числах залежить від локаль
        Locale.setDefault(Locale.US);

        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();

        try {
            System.out.println("=== Калькулятор ===");
            System.out.println("Оберіть операцію: +, -, *, /, sqrt");
            System.out.print("Введіть символ операції: ");
            String op = scanner.nextLine().trim().toLowerCase();

            System.out.print("Введіть перше число (a): ");
            String aRaw = scanner.nextLine().trim();
            double a = Double.parseDouble(aRaw);

            System.out.print("Введіть друге число (b) (для sqrt буде проігноровано): ");
            String bRaw = scanner.nextLine().trim();

            double b = 0.0;
            try {
                b = Double.parseDouble(bRaw);
            } catch (NumberFormatException nfe) {
                if (!op.equals("sqrt")) {
                    throw nfe;
                }
                // Якщо sqrt — ок, просто ігноруємо b
                System.out.println("[Примітка] Для sqrt друге число не потрібне — ігноруємо введення.");
            }

            double result;
            switch (op) {
                case "+":
                    result = calc.add(a, b);
                    System.out.printf("Результат: %.6f%n", result);
                    break;
                case "-":
                    result = calc.subtract(a, b);
                    System.out.printf("Результат: %.6f%n", result);
                    break;
                case "*":
                    result = calc.multiply(a, b);
                    System.out.printf("Результат: %.6f%n", result);
                    break;
                case "/":
                    result = calc.divide(a, b);
                    System.out.printf("Результат: %.6f%n", result);
                    break;
                case "sqrt":
                    // b ігнор
                    result = calc.sqrt(a);
                    System.out.printf("sqrt(%.6f) = %.6f%n", a, result);
                    break;
                default:
                    System.out.println("Невідома операція: " + op + ". Доступні: +, -, *, /, sqrt");
            }

        } catch (NumberFormatException nfe) {
            System.out.println("Помилка: очікувалось число. Приклад коректного вводу:");
            System.out.println("  Операція: +");
            System.out.println("  a: 12.5");
            System.out.println("  b: 3.5");
            System.out.println("  => Результат: 16.000000");
        } catch (InvalidInputException iie) {
            System.out.println("Некоректні дані: " + iie.getMessage());
        } catch (ArithmeticException ae) {
            System.out.println("Арифметична помилка: " + ae.getMessage());
        } catch (Exception e) {
            System.out.println("Сталася неочікувана помилка: " + e.getMessage());
        } finally {
            System.out.println("Операція завершена.");
            scanner.close();
        }
    }
}
