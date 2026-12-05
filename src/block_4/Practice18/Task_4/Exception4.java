// Практическая работа №18. Задание 4.
// Дополнить обработку исключений блоком finally, выполняющимся независимо от результата операции.

package block_4.Practice18.Task_4;

import java.util.Scanner;

public class Exception4 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner( System.in);
        System.out.print( "Enter an integer ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println( 2/i );}
        catch (NumberFormatException e){
            System.out.println("Input must be an integer");
        }
        catch (ArithmeticException e){
            System.out.println("Devision by zero is impossible");;
        }
        finally {
            System.out.println("Program finished");
        }
    }
    public static void main(String[] args) {
        Exception4 demo = new Exception4();
        demo.exceptionDemo();
    }
}
