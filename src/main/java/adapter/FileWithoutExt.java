package adapter;

import model.Order;
import utils.OrderUtils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileWithoutExt implements SourceOrder {
    private final Path file;

    public FileWithoutExt(Path file) {
        this.file = file;
    }

    @Override
    public List<Order> readFileOrder() {
        try {
            List<String> lines = Files.readAllLines(file);
            return OrderUtils.parse(lines, "#");
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл " + file + ": " + e.getMessage());
            throw new UncheckedIOException("Не удалось прочитать файл " + file, e);
        }
    }
}
