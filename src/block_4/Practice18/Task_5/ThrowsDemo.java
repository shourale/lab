// Практическая работа №18. Задание 5.
// Использовать throw для генерации NullPointerException при передаче null в getDetails и
// обработать исключение.

package block_4.Practice18.Task_5;

public class ThrowsDemo {
    public void getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        demo.getDetails(null);
    }
}
