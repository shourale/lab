// Практическая работа №24. Задание 3.
// Создать графический текстовый редактор с использованием фабрики документов, интерфейсов
// IDocument и ICreateDocument, поддержкой создания, открытия и сохранения текстовых файлов.

package block_5.Practice24.Task_3;

import java.io.IOException;
import java.nio.file.Path;

public class CreateTextDocument implements ICreateDocument {
    @Override
    public IDocument CreateNew() {
        return new TextDocument();
    }

    @Override
    public IDocument CreateOpen(Path path) throws IOException {
        return new TextDocument(path);
    }
}

