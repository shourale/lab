// Практическая работа №22. Задание 1.
// Реализовать калькулятор для вычисления арифметических выражений в обратной польской записи с
// использованием стека.

package block_5.Practice22.Task_1;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            calculator c = new calculator();
            try{
            System.out.println(c.calculate(s.nextLine()));
        }
        catch (IllegalArgumentException | ArithmeticException e){
            System.out.println(e.getMessage());}
        }
    }
}
