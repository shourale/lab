// Практическая работа №24. Задание 3.
// Создать графический текстовый редактор с использованием фабрики документов, интерфейсов
// IDocument и ICreateDocument, поддержкой создания, открытия и сохранения текстовых файлов.

package block_5.Practice24.Task_3;

import java.io.IOException;
import java.nio.file.Path;

public interface ICreateDocument {
    IDocument CreateNew();
    IDocument CreateOpen(Path path) throws IOException;
}

