// Практическая работа №18. Задание 1.
// Продемонстрировать возникновение ArithmeticException при делении на ноль и обработать его с
// помощью try/catch.

package block_4.Practice18.Task_1;

public class Exception1 {
    public void exceptionDemo() {
        try{
            System.out.println( 2/0 );
        } catch ( ArithmeticException e ) {
            System.out.println("Attempted division by zero");
        }
//        public void exceptionDemo() {
//            System.out.println( 2 / 0 );
//        }

    }

    public static void main(String[] args) {
        Exception1 demo = new Exception1();
        demo.exceptionDemo();
    }
}
