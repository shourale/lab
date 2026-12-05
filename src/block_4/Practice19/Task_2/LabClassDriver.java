// Практическая работа №19. Задание 2.
// Реализовать поиск и сортировку студентов по средней оценке, предусмотрев собственные исключения
// для пустой строки и отсутствующего студента.

package block_4.Practice19.Task_2;

import java.util.Scanner;

public class LabClassDriver {
    public static void main(String[] args) throws EmptyStringException {
        LabClass.StudentRecord[] students = {
                new Student("Иванов Иван Иванович", 4.2),
                new Student("Петров Пётр Петрович", 4.8),
                new Student("Соколова Анна Сергеевна", 4.5)
        };
        try (Scanner scanner = new Scanner(System.in)) {
            new LabClassUI(new LabClass(students)).run(scanner);
        }
    }
}
