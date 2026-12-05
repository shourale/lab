// Практическая работа №23. Задание 1.
// Реализовать циклическую очередь на массиве в трех вариантах: ArrayQueue, ArrayQueueADT и
// ArrayQueueModule. Реализовать enqueue, dequeue, element, size, isEmpty и clear, описать
// инвариант, предусловия и постусловия и проверить работу очереди. Вариант: ArrayQueueADT.

package block_5.Practice23.Task_1.ArrayQueueADT;

public class Test_ArrayQueueADT {
    public static void main(String[] args) {
        ArrayQueueADT a = new ArrayQueueADT(3);
        ArrayQueueADT b = new ArrayQueueADT(3);

        ArrayQueueADT.enqueue(a, 10);
        ArrayQueueADT.enqueue(a, 20);
        ArrayQueueADT.enqueue(b, 50);

        System.out.println(ArrayQueueADT.size(a));
        System.out.println(ArrayQueueADT.size(b));
        System.out.println(ArrayQueueADT.element(a));
        System.out.println(ArrayQueueADT.dequeue(a));
        System.out.println(ArrayQueueADT.dequeue(b));

        ArrayQueueADT.clear(a);
        System.out.println(ArrayQueueADT.isEmpty(a));
    }
}
