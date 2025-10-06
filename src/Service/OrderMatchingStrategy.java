package Service;

import Entity.Order;
import Entity.Trade;

import java.util.List;
import java.util.Optional;

public interface OrderMatchingStrategy {

    Optional<List<Trade>> executeBuyOrder(Order buyOrder, List<Order> sellOrder);
    Optional<List<Trade>> executeSellOrder(Order sellOrder, List<Order> buyOrder);

}
