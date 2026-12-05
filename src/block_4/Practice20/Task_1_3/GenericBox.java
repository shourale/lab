// Практическая работа №20. Задание 1–3.
// Создать обобщенный класс с тремя параметрами типов, конструктором и методами доступа. Вывести
// имена классов параметров и задать ограничения Comparable, Animal и Serializable.

package block_4.Practice20.Task_1_3;

import java.io.Serializable;

public class GenericBox<T extends Comparable<? super T>, V extends Animal & Serializable, K> {
    private final T first;
    private final V second;
    private final K third;

    public GenericBox(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public T getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    public K getThird() {
        return third;
    }

    public void printClassNames() {
        System.out.println(first.getClass().getName());
        System.out.println(second.getClass().getName());
        System.out.println(third.getClass().getName());
    }

    public static void main(String[] args) {
        GenericBox<String, Animal, Integer> box = new GenericBox<>("Hello", new Animal(), 10);
        box.printClassNames();
    }
}
