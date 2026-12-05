package block_5.Practice24.Task_3;

import java.io.IOException;
import java.nio.file.Path;

public interface ICreateDocument {
    IDocument CreateNew();
    IDocument CreateOpen(Path path) throws IOException;
}

