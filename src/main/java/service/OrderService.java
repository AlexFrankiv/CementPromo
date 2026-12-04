package service;

import discount.DiscountCalculate;
import model.CompanyOrderTotal;
import model.Order;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {
    private final DiscountCalculate discountCalculate;

    public OrderService(DiscountCalculate discountCalculate) {
        this.discountCalculate = discountCalculate;
    }

    public List<CompanyOrderTotal> processOrders(List<Order> unsortedOrders, BigDecimal costKg) {

        List<Order> sortedOrders = new ArrayList<>(unsortedOrders);
        sortedOrders.sort(Comparator.comparing(Order::orderTime));

        Map<String, BigDecimal> companyTotal = new HashMap<>();

        for (int i = 0; i < sortedOrders.size(); i++) {
            Order order = sortedOrders.get(i);
            int percent = discountCalculate.getDiscountPercent(i);

            BigDecimal cost = costCalculator(costKg, percent, order);

            companyTotal.merge(order.company(), cost, BigDecimal::add);
        }

        List<CompanyOrderTotal> result = new ArrayList<>();
        for (Map.Entry<String, BigDecimal> entry : companyTotal.entrySet()) {
            BigDecimal rounded = entry.getValue().setScale(2, RoundingMode.HALF_UP);
            result.add(new CompanyOrderTotal(entry.getKey(), rounded));
        }
        return result;
    }

    private BigDecimal costCalculator(BigDecimal costKg, int percent, Order order) {
        BigDecimal discount = BigDecimal.valueOf(percent);
        BigDecimal factor = BigDecimal.ONE.subtract(discount.movePointLeft(2));
        BigDecimal kg = order.quantityKg();
        BigDecimal result = kg.multiply(costKg).multiply(factor);

        return result;
    }
}
