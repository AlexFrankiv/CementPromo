package utils;

import model.Order;

import java.math.BigDecimal;

public class OrderCostCalculator {
    public BigDecimal costCalculator(BigDecimal costKg, int percent, Order order) {
        BigDecimal discount = BigDecimal.valueOf(percent);
        BigDecimal factor = BigDecimal.ONE.subtract(discount.movePointLeft(2));
        BigDecimal kg = order.quantityKg();
        BigDecimal result = kg.multiply(costKg).multiply(factor);

        return result;
    }
}
