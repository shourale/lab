// Практическая работа №23. Задание 1.
// Реализовать циклическую очередь на массиве в трех вариантах: ArrayQueue, ArrayQueueADT и
// ArrayQueueModule. Реализовать enqueue, dequeue, element, size, isEmpty и clear, описать
// инвариант, предусловия и постусловия и проверить работу очереди. Вариант: ArrayQueueModule.

package block_5.Practice23.Task_1.ArrayQueueModule;

public class Test_ArrayQueueModule {
    public static void main(String[] args) {
        ArrayQueueModule.init(3);

        ArrayQueueModule.enqueue(10);
        ArrayQueueModule.enqueue(20);
        ArrayQueueModule.enqueue(30);

        System.out.println(ArrayQueueModule.size());     // 3
        System.out.println(ArrayQueueModule.element());  // 10
        System.out.println(ArrayQueueModule.dequeue());  // 10

        ArrayQueueModule.enqueue(40);

        System.out.println(ArrayQueueModule.dequeue());  // 20
        System.out.println(ArrayQueueModule.dequeue());  // 30
        System.out.println(ArrayQueueModule.dequeue());  // 40
        System.out.println(ArrayQueueModule.isEmpty());  // true

        ArrayQueueModule.enqueue(50);
        ArrayQueueModule.clear();

        System.out.println(ArrayQueueModule.size());    // 0
        System.out.println(ArrayQueueModule.isEmpty()); // true
    }
}
