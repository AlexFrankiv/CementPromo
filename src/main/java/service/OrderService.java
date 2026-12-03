package service;

import discount.DiscountCalculate;
import model.CompanyOrderTotal;
import model.Order;
import utils.OrderCostCalculator;
import utils.SortOrdersList;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {
    private DiscountCalculate discountCalculate;
    private OrderCostCalculator calculator;

    public OrderService(DiscountCalculate discountCalculate, OrderCostCalculator calculator) {
        this.discountCalculate = discountCalculate;
        this.calculator = calculator;
    }

    public List<CompanyOrderTotal> processOrders(List<Order> unsortedOrders, BigDecimal costKg) {

        List<Order> sortedOrders = SortOrdersList.sortedOrdersByTime(unsortedOrders);

        Map<String, BigDecimal> companyTotal = new HashMap<>();

        for (int i = 0; i < sortedOrders.size(); i++) {
            Order order = sortedOrders.get(i);
            int percent = discountCalculate.getDiscountPercent(i);

            BigDecimal cost = calculator.costCalculator(costKg, percent, order);

            companyTotal.merge(order.company(), cost, BigDecimal::add);
        }

        List<CompanyOrderTotal> result = new ArrayList<>();
        for (Map.Entry<String, BigDecimal> entry : companyTotal.entrySet()) {
            BigDecimal rounded = entry.getValue().setScale(2, RoundingMode.HALF_UP);
            result.add(new CompanyOrderTotal(entry.getKey(), rounded));
        }

        return result;
    }
}
