package adapter;

import model.Order;

import java.util.List;

public interface SourceOrder {
    List<Order> readFileOrder();
}
