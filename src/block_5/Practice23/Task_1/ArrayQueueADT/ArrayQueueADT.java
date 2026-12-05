// Практическая работа №23. Задание 1.
// Реализовать циклическую очередь на массиве в трех вариантах: ArrayQueue, ArrayQueueADT и
// ArrayQueueModule. Реализовать enqueue, dequeue, element, size, isEmpty и clear, описать
// инвариант, предусловия и постусловия и проверить работу очереди. Вариант: ArrayQueueADT.

package block_5.Practice23.Task_1.ArrayQueueADT;

public class ArrayQueueADT {

    // Инвариант:
    // 0 <= size <= array.length
    // 0 <= head < array.length
    // 0 <= tail < array.length
    // tail == (head + size) % array.length
    // Элементы извлекаются в порядке FIFO.

    private int[] array;
    private int head;
    private int tail;
    private int size;

    // Предусловие: capacity > 0.
    // Постусловие: создана пустая очередь.
    public ArrayQueueADT(int capacity) {
        array = new int[capacity];
        head = 0;
        tail = 0;
        size = 0;
    }

    // Предусловие: queue != null.
    // Постусловие: возвращён размер очереди.
    public static int size(ArrayQueueADT queue) {
        return queue.size;
    }

    // Предусловие: queue != null.
    // Постусловие: возвращено true, если очередь пуста.
    public static boolean isEmpty(ArrayQueueADT queue) {
        return queue.size == 0;
    }

    // Предусловие: queue != null, очередь не заполнена.
    // Постусловие: x добавлен в конец, размер увеличен на 1.
    public static void enqueue(ArrayQueueADT queue, int x) {
        if (queue.size == queue.array.length) {
            throw new IllegalStateException("Queue is full");
        } else {
            queue.array[queue.tail] = x;
            queue.tail = (queue.tail + 1) % queue.array.length;
            queue.size++;
        }
    }

    // Предусловие: queue != null, очередь не пуста.
    // Постусловие: первый элемент удалён и возвращён,
    // размер уменьшен на 1.
    public static int dequeue(ArrayQueueADT queue) {
        if (!isEmpty(queue)) {
            int element = queue.array[queue.head];
            queue.head = (queue.head + 1) % queue.array.length;
            queue.size--;
            return element;
        } else {
            return -1;
        }
    }

    // Предусловие: queue != null.
    // Постусловие: очередь пуста.
    public static void clear(ArrayQueueADT queue) {
        queue.size = 0;
        queue.head = 0;
        queue.tail = 0;
    }

    // Предусловие: queue != null, очередь не пуста.
    // Постусловие: возвращён первый элемент без удаления.
    public static int element(ArrayQueueADT queue) {
        if (isEmpty(queue)) {
            throw new IllegalStateException("Queue is empty");
        }

        return queue.array[queue.head];
    }
}