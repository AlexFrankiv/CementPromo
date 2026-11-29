import readFiles.FileWithoutExtParser;
import readFiles.TxtFileParser;

import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        TxtFileParser demo = new TxtFileParser(Path.of("discount_day.txt"));
        demo.parseFile();

        FileWithoutExtParser demo1 = new FileWithoutExtParser(Path.of("discount_day_without_ext"));
        demo1.parseFile();
    }
}
