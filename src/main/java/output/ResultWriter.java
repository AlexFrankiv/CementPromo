package output;

import model.CompanyOrderTotal;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ResultWriter {
    public void writeResult(List<CompanyOrderTotal> totals, Path outputPath) throws IOException {
        List<String> lines = new ArrayList<>();
        for (CompanyOrderTotal total : totals) {
            lines.add(total.company() + " - " + total.totalPrice());
        }
        Files.write(outputPath, lines);
    }
}
