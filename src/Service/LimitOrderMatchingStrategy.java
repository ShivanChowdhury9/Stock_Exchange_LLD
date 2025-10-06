package Service;

import Entity.Order;
import Entity.Trade;

import java.util.List;
import java.util.Optional;

public class LimitOrderMatchingStrategy implements OrderMatchingStrategy{

    @Override
    public Optional<List<Trade>> executeBuyOrder(Order buyOrder, List<Order> sellOrder) {
        return Optional.empty();
    }

    @Override
    public Optional<List<Trade>> executeSellOrder(Order sellOrder, List<Order> buyOrder) {
        return Optional.empty();
    }
}
