// Практическая работа №23. Задание 1.
// Реализовать циклическую очередь на массиве в трех вариантах: ArrayQueue, ArrayQueueADT и
// ArrayQueueModule. Реализовать enqueue, dequeue, element, size, isEmpty и clear, описать
// инвариант, предусловия и постусловия и проверить работу очереди. Вариант: ArrayQueueModule.

package block_5.Practice23.Task_1.ArrayQueueModule;

public class ArrayQueueModule {

    // Инвариант:
    // 0 <= size <= array.length
    // 0 <= head < array.length
    // 0 <= tail < array.length
    // tail == (head + size) % array.length
    // Элементы извлекаются в порядке FIFO.

    private static int[] array;
    private static int head;
    private static int tail;
    private static int size;

    // Предусловие: capacity > 0.
    // Постусловие: создана пустая очередь.
    public static void init(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        array = new int[capacity];
        head = 0;
        tail = 0;
        size = 0;
    }

    // Предусловие: очередь инициализирована.
    // Постусловие: возвращён размер очереди.
    public static int size() {
        return size;
    }

    // Предусловие: очередь инициализирована.
    // Постусловие: возвращено true, если очередь пуста.
    public static boolean isEmpty() {
        return size == 0;
    }

    // Предусловие: очередь инициализирована и не заполнена.
    // Постусловие: x добавлен в конец, размер увеличен на 1.
    public static void enqueue(int x) {
        if (size == array.length) {
            throw new IllegalStateException("Queue is full");
        } else {
            array[tail] = x;
            tail = (tail + 1) % array.length;
            size++;
        }
    }

    // Предусловие: очередь инициализирована и не пуста.
    // Постусловие: первый элемент удалён и возвращён,
    // размер уменьшен на 1.
    public static int dequeue() {
        if (!isEmpty()) {
            int element = array[head];
            head = (head + 1) % array.length;
            size--;
            return element;
        } else {
            throw new IllegalStateException("Queue is empty");
        }
    }

    // Предусловие: очередь инициализирована.
    // Постусловие: очередь пуста.
    public static void clear() {
        size = 0;
        head = 0;
        tail = 0;
    }

    // Предусловие: очередь инициализирована и не пуста.
    // Постусловие: возвращён первый элемент без удаления.
    public static int element() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        return array[head];
    }
}