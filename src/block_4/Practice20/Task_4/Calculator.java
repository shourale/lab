// Практическая работа №20. Задание 4.
// Создать обобщенный класс MinMax для поиска минимального и максимального элементов массива, а
// также калькулятор с обобщенными методами арифметических операций.

package block_4.Practice20.Task_4;

public class Calculator {
    public static <T extends Number, V extends Number> double sum(T first, V second) {
        return first.doubleValue() + second.doubleValue();
    }

    public static <T extends Number, V extends Number> double multiply(T first, V second) {
        return first.doubleValue() * second.doubleValue();
    }

    public static <T extends Number, V extends Number> double divide(T first, V second) {
        return first.doubleValue() / second.doubleValue();
    }

    public static <T extends Number, V extends Number> double subtraction(T first, V second) {
        return first.doubleValue() - second.doubleValue();
    }

    public static void main(String[] args) {
        System.out.println(sum(6, 2.5));
        System.out.println(multiply(6, 2.5));
        System.out.println(divide(6, 2.5));
        System.out.println(subtraction(6, 2.5));
    }
}
