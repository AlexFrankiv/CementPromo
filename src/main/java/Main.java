import model.CompanyOrderTotal;
import model.Order;
import readFiles.SourceOrder;
import readFiles.FileWithoutExt;
import readFiles.TxtFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        List<SourceOrder> listFiles = List.of(
                new FileWithoutExt(Path.of("discount_day_without_ext")),
                new TxtFile(Path.of("discount_day.txt")));

//        for (SourceOrder src : lsitFiles) {
//            src.readFileOrder();
//        }
        List<Order> allOrders = new ArrayList<>();
        for(SourceOrder src : listFiles) {
            allOrders.addAll(src.readFileOrder());
        }
        System.out.println("--------------");
        List<Order> sortedOrders = SortOrdersList.sortedOrdersByTime(allOrders);
//        sortedOrders.forEach(System.out::println);

        System.out.println("----------------");
        OrderCostCalculator calculator = new OrderCostCalculator();
        int demoPercent = 50;
        int stepPercent = 5;
        BigDecimal costKg = new BigDecimal(10);
        Map<String, BigDecimal> companyTotal = new HashMap<>();
        for(int i = 0; i < sortedOrders.size(); i++) {
            Order order = sortedOrders.get(i);
            int discount = demoPercent - (stepPercent * i);
            int currentDiscount = Math.max(0, discount);
            BigDecimal cost = calculator.costCalculator(costKg, currentDiscount, order);

            companyTotal.merge(order.company(), cost, BigDecimal::add);
        }

//        System.out.println("--- ИТОГИ ПО КОМПАНИЯМ ---");
//        companyTotal.forEach((company, total) -> {
//            System.out.println(company + " - " + total);
//        });

        List<String> linesToWrite = new ArrayList<>();
        for (Map.Entry<String, BigDecimal> entry : companyTotal.entrySet()) {
            BigDecimal roundedTotal = entry.getValue().setScale(2, RoundingMode.HALF_UP);
            String line = entry.getKey() + " - " + roundedTotal;
            linesToWrite.add(line);
        }
        try {
            Files.write(Path.of("result.txt"), linesToWrite);
            System.out.println("Успешно записано в result.txt");
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }

    }
}
