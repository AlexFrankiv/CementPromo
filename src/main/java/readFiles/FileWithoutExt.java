package readFiles;

import model.Order;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileWithoutExt implements SourceOrder {
    private Path file;

    public FileWithoutExt(Path file) {
        this.file = file;
    }

    @Override
    public List<Order> readFileOrder() {
        List<Order> result = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(file)) {
                if (line.isBlank()) {
                    continue;
                }
                String[] p = line.split("#");
                result.add(new Order(
                        LocalDateTime.parse(p[0].trim()),
                        p[1].trim(),
                        new BigDecimal(p[2].trim())));
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Файл " +file + " не найден");
        }
        System.out.println(result);
        return result;
    }
}
