package Entity;

import java.util.Comparator;
import java.util.PriorityQueue;

public class OrderBook {

    private PriorityQueue<Order> buyOrders = new PriorityQueue<>(
            Comparator.comparingLong(Order::getPrice).reversed()
                    .thenComparing(Order::getOrderPlacedTime)
    );

    private PriorityQueue<Order> sellOrders = new PriorityQueue<>(
            Comparator.comparingLong(Order::getPrice)
                    .thenComparing(Order::getOrderPlacedTime)
    );

    public PriorityQueue<Order> getBuyOrders() {
        return buyOrders;
    }

    public void setBuyOrders(PriorityQueue<Order> buyOrders) {
        this.buyOrders = buyOrders;
    }

    public PriorityQueue<Order> getSellOrders() {
        return sellOrders;
    }

    public void setSellOrders(PriorityQueue<Order> sellOrders) {
        this.sellOrders = sellOrders;
    }
}
