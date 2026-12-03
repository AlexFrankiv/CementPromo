package utils;

import model.Order;

import java.util.Comparator;
import java.util.List;

public class SortOrdersList {
    public static List<Order> sortedOrdersByTime(List<Order> listOrders) {
        return listOrders.stream().sorted(Comparator.comparing(Order::orderTime)).toList();
    }
}
