// Практическая работа №24. Задание 3.
// Создать графический текстовый редактор с использованием фабрики документов, интерфейсов
// IDocument и ICreateDocument, поддержкой создания, открытия и сохранения текстовых файлов.

package block_5.Practice24.Task_3;

import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextDocument implements IDocument {
    private final JTextArea textArea = new JTextArea();
    private Path path;

    public TextDocument() {
    }

    public TextDocument(Path path) throws IOException {
        textArea.setText(Files.readString(path));
        this.path = path;
    }

    @Override
    public JComponent getView() {
        return new JScrollPane(textArea);
    }

    @Override
    public Path getPath() {
        return path;
    }

    @Override
    public void save(Path path) throws IOException {
        Files.writeString(path, textArea.getText());
        this.path = path;
    }
}

