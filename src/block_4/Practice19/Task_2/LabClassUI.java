// Практическая работа №19. Задание 2.
// Реализовать поиск и сортировку студентов по средней оценке, предусмотрев собственные исключения
// для пустой строки и отсутствующего студента.

package block_4.Practice19.Task_2;

import java.util.Scanner;

public class LabClassUI {
    private final LabClass labClass;

    public LabClassUI(LabClass labClass) {
        this.labClass = labClass;
    }

    public void run(Scanner scanner) {
        while (true) {
            System.out.println("1 — сортировать по среднему баллу");
            System.out.println("2 — найти по ФИО");
            System.out.println("0 — выход");
            if (!scanner.hasNextLine()) {
                return;
            }

            switch (scanner.nextLine().strip()) {
                case "1" -> {
                    for (LabClass.StudentRecord student : labClass.sortByScore()) {
                        System.out.println(student);
                    }
                }
                case "2" -> {
                    System.out.print("Введите ФИО: ");
                    if (!scanner.hasNextLine()) {
                        return;
                    }
                    try {
                        System.out.println(labClass.findByName(scanner.nextLine()));
                    } catch (EmptyStringException | StudentNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "0" -> { return; }
                default -> System.out.println("Выберите пункт меню");
            }
        }
    }
}
