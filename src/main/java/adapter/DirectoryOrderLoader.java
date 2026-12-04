package adapter;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class DirectoryOrderLoader {
    private final Path directory;

    public DirectoryOrderLoader(Path directory) {

        this.directory = directory;
    }
    public List<SourceOrder> loadSources() {
        try (Stream<Path> paths = Files.list(directory)) {
            return paths
                    .filter(Files::isRegularFile)
                    .map(InputFilesResolver::create)
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось прочитать директорию " + directory, e);
        }
    }
}
