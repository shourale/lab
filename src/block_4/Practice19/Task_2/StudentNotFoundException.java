// Практическая работа №19. Задание 2.
// Реализовать поиск и сортировку студентов по средней оценке, предусмотрев собственные исключения
// для пустой строки и отсутствующего студента.

package block_4.Practice19.Task_2;

public class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
