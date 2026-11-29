package readFiles;

import model.Order;

import java.util.List;

public interface FileParser {
    List<Order> parseFile();
}
