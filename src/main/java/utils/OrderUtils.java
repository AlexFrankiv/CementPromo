package utils;

import model.Order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderUtils {
    private OrderUtils() {
    }

    public static List<Order> parse(List<String> lines, String delimiter) {
        List<Order> result = new ArrayList<>();
        for (String line : lines) {
            if (line.isBlank()) continue;

            String[] p = line.split(delimiter);

            if (p.length < 3) {
                System.out.println("Ошибка: недостаточно данных в строке: " + line);
                continue;
            }

            try {
                LocalDateTime time = LocalDateTime.parse(p[0].trim());
                String company = p[1].trim();
                BigDecimal kg = new BigDecimal(p[2].trim());
                result.add(new Order(time, company, kg));
            } catch (Exception e) {
                System.out.println("Ошибка парсинга строки: " + line + ". Причина: " + e.getMessage());
            }
        }
        return result;
    }
}
