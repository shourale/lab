// Практическая работа №20. Задание 4.
// Создать обобщенный класс MinMax для поиска минимального и максимального элементов массива, а
// также калькулятор с обобщенными методами арифметических операций.

package block_4.Practice20.Task_4;

public class MinMax<T extends Comparable<? super T>> {
    private final T[] elements;

    public MinMax(T[] elements) {
        if (elements.length == 0) {
            throw new IllegalArgumentException("Массив пуст");
        }
        this.elements = elements.clone();
    }

    public T min() {
        T result = elements[0];
        for (T element : elements) {
            if (element.compareTo(result) < 0) {
                result = element;
            }
        }
        return result;
    }

    public T max() {
        T result = elements[0];
        for (T element : elements) {
            if (element.compareTo(result) > 0) {
                result = element;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        MinMax<Integer> minMax = new MinMax<>(new Integer[]{3, 1, 8});
        System.out.println(minMax.min());
        System.out.println(minMax.max());
    }
}
