// Практическая работа №24. Задание 3.
// Создать графический текстовый редактор с использованием фабрики документов, интерфейсов
// IDocument и ICreateDocument, поддержкой создания, открытия и сохранения текстовых файлов.

package block_5.Practice24.Task_3;

import javax.swing.*;
import java.awt.BorderLayout;
import java.io.IOException;
import java.nio.file.Path;

public class Editor extends JFrame {
    private final ICreateDocument factory;
    private IDocument document;

    public Editor(ICreateDocument factory) {
        this.factory = factory;

        setTitle("Редактор");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenu file = new JMenu("File");
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        newItem.addActionListener(e -> showDocument(factory.CreateNew()));
        openItem.addActionListener(e -> openDocument());
        saveItem.addActionListener(e -> saveDocument());
        exitItem.addActionListener(e -> dispose());

        file.add(newItem);
        file.add(openItem);
        file.add(saveItem);
        file.add(exitItem);

        JMenuBar menuBar = new JMenuBar();
        menuBar.add(file);
        setJMenuBar(menuBar);

        showDocument(factory.CreateNew());
    }

    // Каркас работает только с интерфейсом документа.
    private void showDocument(IDocument document) {
        this.document = document;
        getContentPane().removeAll();
        getContentPane().add(document.getView(), BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private void openDocument() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                showDocument(factory.CreateOpen(chooser.getSelectedFile().toPath()));
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Не удалось открыть файл");
            }
        }
    }

    private void saveDocument() {
        Path path = document.getPath();
        if (path == null) {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
                return;
            }
            path = chooser.getSelectedFile().toPath();
        }

        try {
            document.save(path);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Не удалось сохранить файл");
        }
    }
}

