// Практическая работа №18. Задание 7.
// Объявить проверяемое исключение через throws, генерировать его при пустом ключе и обработать в
// вызывающем коде.

package block_4.Practice18.Task_7;

import java.util.Scanner;

public class ThrowsDemo {
    public void getKey() throws Exception {
        Scanner myScanner = new Scanner(System.in);
        String key = myScanner.nextLine();
        printDetails(key);
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        try {
            demo.getKey();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
