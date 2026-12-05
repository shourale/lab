// Практическая работа №21. Задание 2–3.
// Создать обобщенный класс для хранения массива произвольного типа и получения элемента по
// индексу.

package block_4.Practice21.Task_2_3;

import java.lang.reflect.Array;

public class ArrayStorage<A> {
    private final A array;

    public ArrayStorage(A array) {
        if (array == null || !array.getClass().isArray()) {
            throw new IllegalArgumentException("Передайте массив");
        }
        this.array = array;
    }

    public Object get(int index) {
        return Array.get(array, index);
    }

    public static void main(String[] args) {
        ArrayStorage<int[]> numbers = new ArrayStorage<>(new int[]{10, 20, 30});
        ArrayStorage<long[]> longNumbers = new ArrayStorage<>(new long[]{40L, 50L});
        ArrayStorage<String[]> words = new ArrayStorage<>(new String[]{"one", "two"});
        System.out.println(numbers.get(1));
        System.out.println(longNumbers.get(0));
        System.out.println(words.get(0));
    }
}
