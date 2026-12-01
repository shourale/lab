package block_4.Practice19.Task_2;

import java.util.Arrays;
import java.util.Comparator;

public class LabClass {
    public interface StudentRecord {
        String getFullName();
        double getScore();
    }

    private final StudentRecord[] students;

    public LabClass(StudentRecord[] students) {
        this.students = students.clone();
    }

    public StudentRecord[] sortByScore() {
        Arrays.sort(students, Comparator.comparingDouble(StudentRecord::getScore).reversed());
        return students.clone();
    }

    public StudentRecord findByName(String fullName)
            throws EmptyStringException, StudentNotFoundException {
        String name = Student.requireName(fullName);
        for (StudentRecord student : students) {
            if (student.getFullName().equalsIgnoreCase(name)) {
                return student;
            }
        }
        throw new StudentNotFoundException("Студент не найден: " + name);
    }
}
