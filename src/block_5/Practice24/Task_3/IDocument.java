package block_5.Practice24.Task_3;

import javax.swing.JComponent;
import java.io.IOException;
import java.nio.file.Path;

public interface IDocument {
    JComponent getView();
    Path getPath();
    void save(Path path) throws IOException;
}

