// Практическая работа №22. Задание 1.
// Реализовать калькулятор для вычисления арифметических выражений в обратной польской записи с
// использованием стека.

package block_5.Practice22.Task_1;
import java.util.Scanner;
import java.util.Stack;
public class calculator {
    public double calculate(String expr){
        Stack<Double> stack= new Stack<>();
        String[] tokens=expr.trim().split("\\s+");
        for (String token:tokens){
            try{
                double number = Double.parseDouble(token);
                stack.push(number);
            }
            catch (NumberFormatException e){
                if (stack.size()>1) {
                    double b = stack.pop();
                    double a = stack.pop();

                switch (token){
                    case "+"->stack.push(a+b);
                    case "-"->stack.push(a-b);
                    case "*"->stack.push(a*b);
                    case "/" -> {
                        if (b == 0) {
                            throw new ArithmeticException("Деление на ноль");
                        }
                        stack.push(a / b);
                    }
                    default -> throw new IllegalArgumentException("Неизвестный оператор");
                }}
                else {
                    throw new IllegalArgumentException("Недостаточно операндов");
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Некорректное выражение");
        }
        return stack.pop();
    }
}
