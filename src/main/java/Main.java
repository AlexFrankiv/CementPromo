import adapter.DirectoryOrderLoader;
import discount.DiscountCalculate;
import discount.LinearDiscount;
import model.CompanyOrderTotal;
import model.Order;
import output.ResultWriter;
import adapter.SourceOrder;
import service.OrderService;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final BigDecimal COST_KG = new BigDecimal("10");
    private static final int START_PERCENT = 50;
    private static final int STEP_PERCENT = 5;

    private static final Path INPUT_DIR = Path.of("inputFiles");
    private static final Path OUTPUT_DIR = Path.of("outputFiles");
    private static final Path RESULT_FILE = OUTPUT_DIR.resolve("result.txt");

    public static void main(String[] args) {
        DirectoryOrderLoader loader = new DirectoryOrderLoader(INPUT_DIR);
        List<SourceOrder> orderSources = loader.loadSources();

        List<Order> allOrders = new ArrayList<>();
        for (SourceOrder src : orderSources) {
            try {
                allOrders.addAll(src.readFileOrder());
            } catch (UncheckedIOException e) {
                System.err.println("Файл пропущен: " + e.getMessage());
            }
        }

        DiscountCalculate discountCalc = new LinearDiscount(START_PERCENT, STEP_PERCENT);
        OrderService service = new OrderService(discountCalc);
        List<CompanyOrderTotal> totals = service.processOrders(allOrders, COST_KG);
        try {
            Files.createDirectories(OUTPUT_DIR);

            ResultWriter writer = new ResultWriter();
            writer.writeResult(totals, RESULT_FILE);
            System.out.println("Записано в " + RESULT_FILE.toAbsolutePath());
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при записи файла: " + RESULT_FILE, e);
        }

    }
}
