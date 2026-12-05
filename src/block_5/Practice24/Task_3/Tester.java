// Практическая работа №24. Задание 3.
// Создать графический текстовый редактор с использованием фабрики документов, интерфейсов
// IDocument и ICreateDocument, поддержкой создания, открытия и сохранения текстовых файлов.

package block_5.Practice24.Task_3;

import javax.swing.SwingUtilities;

public class Tester {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Editor(new CreateTextDocument()).setVisible(true));
    }
}

