package adapter;

import java.nio.file.Path;

public class InputFilesResolver {
    public static SourceOrder create(Path filePath) {
        String fileName = filePath.getFileName().toString().toLowerCase();

        if (fileName.endsWith(".txt")) {
            return new TxtFile(filePath);
        } else {
            return new FileWithoutExt(filePath);
        }
    }
}
