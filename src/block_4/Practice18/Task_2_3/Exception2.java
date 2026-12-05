// Практическая работа №18. Задание 2–3.
// Ввести целое число, выполнить деление 2 на него и обработать исключения при некорректном вводе
// и делении на ноль. Рассмотреть отдельные обработчики и общий catch (Exception).

package block_4.Practice18.Task_2_3;
import java.util.Scanner;
public class Exception2 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner( System.in);
        System.out.print( "Enter an integer ");
        String intString = myScanner.next();
        try {
        int i = Integer.parseInt(intString);
        System.out.println( 2/i );}
        catch (Exception e){
            System.out.println("Input error "+e);
        }
//        catch (NumberFormatException e){
//            System.out.println("Input must be an integer");
//        }
//        catch (ArithmeticException e){
//            System.out.println("Devision by zero is impossible");;
//        }
    }
    public static void main(String[] args) {
        Exception2 demo = new Exception2();
        demo.exceptionDemo();
    }
}
