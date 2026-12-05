// Практическая работа №21. Задание 4.
// Получить содержимое заданного каталога в виде списка и вывести первые пять элементов.

package block_4.Practice21.Task_4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class DirectoryContents {
    public static List<Path> readDirectory(Path directory) throws IOException {
        try (Stream<Path> contents = Files.list(directory)) {
            return contents.sorted().toList();
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите путь к каталогу: ");
            Path directory = Path.of(scanner.nextLine());
            List<Path> contents = readDirectory(directory);
            for (int i = 0; i < Math.min(5, contents.size()); i++) {
                System.out.println(contents.get(i).getFileName());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
