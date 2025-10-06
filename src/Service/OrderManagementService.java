package Service;

import Entity.Order;
import Entity.OrderBook;
import Entity.Trade;
import Enum.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class OrderManagementService {

    //Per stock symbol -> OrderBook(Buy and Sell)
    private ConcurrentHashMap<String, OrderBook> OrderDB;
    //Per User trades for now
    private ConcurrentHashMap<String,List<Trade>> TradeDB;

    public OrderManagementService() {
        this.OrderDB = new ConcurrentHashMap<>();
        this.TradeDB = new ConcurrentHashMap<>();
    }

    //Here we can use Strategy design Pattern and shift the code logic to the respective methods instead of if-else logic
    public void placeOrder(Order order) {

        String stock = order.getStockSymbol();
        OrderType type = order.getOrderType();

        if(type == OrderType.BUY) {
            OrderBook orderBook = OrderDB.computeIfAbsent(stock, s -> new OrderBook());
            synchronized (orderBook) {
                if(order.getPrice() < orderBook.getSellOrders().peek().getPrice()) {
                    orderBook.getBuyOrders().add(order);
                    return;
                }
                //We can partially or fully trade
                Long initialQuantity = order.getQuantity();
                Long limitPrice = order.getPrice();

                List<Trade> tradeList = TradeDB.computeIfAbsent(order.getUserId(),t -> new ArrayList<>());

                while(!orderBook.getSellOrders().isEmpty() && orderBook.getSellOrders().peek().getPrice() <= limitPrice && initialQuantity!=0)
                {
                    Order currSellOrder = orderBook.getSellOrders().poll();
                    Long quantityCanBeRelaxed = Math.min(currSellOrder.getQuantity(),initialQuantity);
                    initialQuantity -= quantityCanBeRelaxed;
                    order.setQuantity(order.getQuantity() - quantityCanBeRelaxed);
                    currSellOrder.setQuantity(currSellOrder.getQuantity() - quantityCanBeRelaxed);

                    //Create Trades here
                    Trade curTrade = new Trade(order.getOrderId(),currSellOrder.getOrderId(),stock,quantityCanBeRelaxed, currSellOrder.getPrice(), Instant.now());
                    tradeList.add(curTrade);

                    if(currSellOrder.getQuantity()>0) {
                        orderBook.getSellOrders().add(currSellOrder);
                    }
                }

                //partial trade should be added to the OrderBook
                if(initialQuantity!=0) {
                    order.setQuantity(initialQuantity);
                    orderBook.getBuyOrders().add(order);
                }
            }
        }

        else {

            OrderBook orderBook = OrderDB.computeIfAbsent(stock, s -> new OrderBook());
            synchronized (orderBook) {
                if(order.getPrice() > orderBook.getBuyOrders().peek().getPrice()) {
                    orderBook.getSellOrders().add(order);
                    return;
                }

                //We can partially or fully trade
                Long initialQuantity = order.getQuantity();
                Long limitPrice = order.getPrice();

                List<Trade> tradeList = TradeDB.computeIfAbsent(order.getUserId(),t -> new ArrayList<>());

                while(!orderBook.getBuyOrders().isEmpty() && orderBook.getBuyOrders().peek().getPrice() >= limitPrice && initialQuantity!=0)
                {
                    Order currBuyOrder = orderBook.getBuyOrders().poll();
                    Long quantityCanBeRelaxed = Math.min(currBuyOrder.getQuantity(),initialQuantity);
                    initialQuantity -= quantityCanBeRelaxed;
                    order.setQuantity(order.getQuantity() - quantityCanBeRelaxed);
                    currBuyOrder.setQuantity(currBuyOrder.getQuantity() - quantityCanBeRelaxed);

                    //Create Trades here
                    Trade curTrade = new Trade(currBuyOrder.getOrderId(), order.getOrderId(), stock, quantityCanBeRelaxed, currBuyOrder.getPrice(), Instant.now());
                    tradeList.add(curTrade);

                    if(currBuyOrder.getQuantity()>0) {
                        orderBook.getBuyOrders().add(currBuyOrder);
                    }
                }

                //partial trade should be added to the OrderBook
                if(initialQuantity!=0) {
                    order.setQuantity(initialQuantity);
                    orderBook.getSellOrders().add(order);
                }

            }
        }

    }
}
