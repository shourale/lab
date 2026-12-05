// Практическая работа №19. Задание 1.
// Реализовать проверку ИНН покупателя при оформлении интернет-заказа с использованием
// собственного исключения для недействительного ИНН.

package block_4.Practice19.Task_1;

import java.util.Scanner;

public class OnlineOrder {
    private static final int[] FIRST_WEIGHTS = {7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
    private static final int[] SECOND_WEIGHTS = {3, 7, 2, 4, 10, 3, 5, 9, 4, 6, 8};

    public static void checkInn(String inn) throws InvalidInnException {
        if (!inn.matches("[0-9]{12}") || inn.equals("000000000000") || checkDigit(inn, FIRST_WEIGHTS) != inn.charAt(10) - '0' || checkDigit(inn, SECOND_WEIGHTS) != inn.charAt(11) - '0') {
            throw new InvalidInnException("Недействительный ИНН");
        }
    }

    private static int checkDigit(String inn, int[] weights) {
        int sum = 0;
        for (int i = 0; i < weights.length; i++) {
            sum += (inn.charAt(i) - '0') * weights[i];
        }
        return sum % 11 % 10;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите ФИО: ");
            String name = scanner.nextLine().strip();
            System.out.print("Введите ИНН: ");
            String inn = scanner.nextLine().strip();

            try {
                checkInn(inn);
                System.out.println("Заказ оформлен: " + name);
            } catch (InvalidInnException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
