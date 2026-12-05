// Практическая работа №23. Задание 1.
// Реализовать циклическую очередь на массиве в трех вариантах: ArrayQueue, ArrayQueueADT и
// ArrayQueueModule. Реализовать enqueue, dequeue, element, size, isEmpty и clear, описать
// инвариант, предусловия и постусловия и проверить работу очереди. Вариант: ArrayQueue.

package block_5.Practice23.Task_1.ArrayQueue;

public class ArrayQueue {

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
    // Постусловие: создана пустая очередь заданной вместимости.
    public ArrayQueue(int capacity) {
        array = new int[capacity];
        head = 0;
        tail = 0;
        size = 0;
    }

    // Предусловие: отсутствует.
    // Постусловие: возвращено количество элементов очереди,
    // состояние очереди не изменилось.
    public int size() {
        return size;
    }

    // Предусловие: отсутствует.
    // Постусловие: возвращено true, если очередь пуста,
    // иначе false. Состояние очереди не изменилось.
    public boolean isEmpty() {
        return size == 0;
    }

    // Предусловие: очередь не заполнена.
    // Постусловие: элемент x добавлен в конец очереди,
    // размер увеличен на 1, порядок элементов сохранён.
    public void enqueue(int x) {
        if (size == array.length) {
            throw new IllegalStateException("Queue is full");
        } else {
            array[tail] = x;
            tail = (tail + 1) % array.length;
            size++;
        }
    }

    // Предусловие: очередь не пуста.
    // Постусловие: первый элемент удалён и возвращён,
    // размер уменьшен на 1, порядок остальных элементов сохранён.
    public int dequeue() {
        if (!isEmpty()) {
            int element = array[head];
            head = (head + 1) % array.length;
            size--;
            return element;
        } else {
            return -1;
        }
    }

    // Предусловие: отсутствует.
    // Постусловие: очередь пуста, size = 0,
    // head = 0, tail = 0.
    public void clear() {
        size = 0;
        head = 0;
        tail = 0;
    }

    // Предусловие: очередь не пуста.
    // Постусловие: возвращён первый элемент очереди,
    // состояние очереди не изменилось.
    public int element() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return array[head];
    }
}