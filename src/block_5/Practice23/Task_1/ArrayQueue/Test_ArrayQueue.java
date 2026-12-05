// Практическая работа №23. Задание 1.
// Реализовать циклическую очередь на массиве в трех вариантах: ArrayQueue, ArrayQueueADT и
// ArrayQueueModule. Реализовать enqueue, dequeue, element, size, isEmpty и clear, описать
// инвариант, предусловия и постусловия и проверить работу очереди. Вариант: ArrayQueue.

package block_5.Practice23.Task_1.ArrayQueue;

public class Test_ArrayQueue {
    public static void main(String[] args) {
        ArrayQueue a = new ArrayQueue(3);
        a.enqueue(10);
        a.enqueue(20);
        a.enqueue(30);

        System.out.println(a.size());     // 3
        System.out.println(a.element());  // 10
        System.out.println(a.dequeue());  // 10
        System.out.println(a.size());     // 2

        a.enqueue(40);

        System.out.println(a.dequeue());  // 20
        System.out.println(a.dequeue());  // 30
        System.out.println(a.dequeue());  // 40
        System.out.println(a.isEmpty());  // true

        a.enqueue(50);
        a.clear();

        System.out.println(a.size());     // 0
        System.out.println(a.isEmpty());  // true


    }
}