// Практическая работа №19. Задание 1.
// Реализовать проверку ИНН покупателя при оформлении интернет-заказа с использованием
// собственного исключения для недействительного ИНН.

package block_4.Practice19.Task_1;

public class InvalidInnException extends Exception {
    public InvalidInnException(String message) {
        super(message);
    }
}
