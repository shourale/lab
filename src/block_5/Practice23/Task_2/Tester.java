// Практическая работа №23. Задание 2.
// Создать интерфейс Queue и абстрактный класс AbstractQueue для общей логики очередей.
// Реализовать ArrayQueue на массиве и LinkedQueue на связном списке, проверить их работу.

package block_5.Practice23.Task_2;

public class Tester {
    public static void main(String[] args) {
        System.out.println("Тестирование ArrayQueue:");
        test(new ArrayQueue(3));

        System.out.println("\nТестирование LinkedQueue:");
        test(new LinkedQueue());
    }

    public static void test(Queue queue) {
        System.out.println(queue.isEmpty()); // true

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println(queue.size());    // 3
        System.out.println(queue.element()); // 10
        System.out.println(queue.dequeue()); // 10

        queue.enqueue(40);

        System.out.println(queue.dequeue()); // 20
        System.out.println(queue.dequeue()); // 30
        System.out.println(queue.dequeue()); // 40
        System.out.println(queue.isEmpty()); // true

        queue.enqueue(50);
        queue.clear();

        System.out.println(queue.size());    // 0
        System.out.println(queue.isEmpty()); // true

        try {
            queue.dequeue();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        try {
            queue.element();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
