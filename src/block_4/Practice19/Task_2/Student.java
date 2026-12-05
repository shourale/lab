// Практическая работа №19. Задание 2.
// Реализовать поиск и сортировку студентов по средней оценке, предусмотрев собственные исключения
// для пустой строки и отсутствующего студента.

package block_4.Practice19.Task_2;

public class Student implements LabClass.StudentRecord {
    private final String fullName;
    private final double score;

    public Student(String fullName, double score) throws EmptyStringException {
        this.fullName = requireName(fullName);
        this.score = score;
    }

    static String requireName(String fullName) throws EmptyStringException {
        if (fullName.isBlank()) {
            throw new EmptyStringException("Введите ФИО студента");
        }
        return fullName.strip();
    }

    @Override
    public String getFullName() {
        return fullName;
    }

    @Override
    public double getScore() {
        return score;
    }

    @Override
    public String toString() {
        return fullName + " — " + score;
    }
}
