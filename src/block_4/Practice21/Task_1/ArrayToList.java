// Практическая работа №21. Задание 1.
// Написать обобщенный метод преобразования массива элементов в список.

package block_4.Practice21.Task_1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayToList {
    public static <T> List<T> toList(T[] array) {
        List<T> result = new ArrayList<>(array.length);
        Collections.addAll(result, array);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(toList(new String[]{"one", "two"}));
        System.out.println(toList(new Integer[]{1, 2, 3}));
    }
}
