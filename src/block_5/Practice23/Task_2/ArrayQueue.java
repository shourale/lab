// Практическая работа №23. Задание 2.
// Создать интерфейс Queue и абстрактный класс AbstractQueue для общей логики очередей.
// Реализовать ArrayQueue на массиве и LinkedQueue на связном списке, проверить их работу.

package block_5.Practice23.Task_2;

public class ArrayQueue extends AbstractQueue{

    // Инвариант:
    // 0 <= size <= array.length
    // 0 <= head < array.length
    // 0 <= tail < array.length
    // tail == (head + size) % array.length
    // Элементы извлекаются в порядке FIFO.

    private int[] array;
    private int head;
    private int tail;

    public ArrayQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть больше нуля");
        }
        array = new int[capacity];
        head = 0;
        tail = 0;
    }

    @Override
    protected void enqueueImpl(int x) {
        if (size() == array.length) {
            throw new IllegalStateException("Очередь заполнена");
        } else {
            array[tail] = x;
            tail = (tail + 1) % array.length;
        }
    }

    @Override
    protected int dequeueImpl() {
            int element = array[head];
            head = (head + 1) % array.length;
            return element;
    }

    @Override
    protected void clearImpl() {

        head = 0;
        tail = 0;
    }

    @Override
    protected int elementImpl() {
        return array[head];
    }
}