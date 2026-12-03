import discount.DiscountCalculate;
import discount.LinearDiscount;
import model.CompanyOrderTotal;
import model.Order;
import output.ResultWriter;
import readFiles.SourceOrder;
import readFiles.FileWithoutExt;
import readFiles.TxtFile;
import service.OrderService;
import utils.OrderCostCalculator;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        BigDecimal costKg = new BigDecimal("10");
        int startPercent = 50;
        int stepPercent = 5;

        List<SourceOrder> listFiles = List.of(
                new FileWithoutExt(Path.of("discount_day_without_ext")),
                new TxtFile(Path.of("discount_day.txt"))
        );

        List<Order> allOrders = new ArrayList<>();
        for (SourceOrder src : listFiles) {
            allOrders.addAll(src.readFileOrder());
        }

        DiscountCalculate discountCalc = new LinearDiscount(startPercent, stepPercent);
        OrderCostCalculator calculator = new OrderCostCalculator();
        OrderService service = new OrderService(discountCalc, calculator);

        List<CompanyOrderTotal> totals = service.processOrders(allOrders, costKg);

        ResultWriter writer = new ResultWriter();
        try {
            writer.writeResult(totals, Path.of("result.txt"));
            System.out.println("Успешно записано в result.txt");
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }

    }
}
