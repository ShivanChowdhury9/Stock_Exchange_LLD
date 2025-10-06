package Entity;
import Enum.*;

import java.time.Instant;

public class Order {

    private String orderId;
    private String userId;
    private OrderType orderType;
    private String stockSymbol;
    private Long quantity;
    private Long price;
    private Instant orderPlacedTime;
    private OrderStatus OrderStatus;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Instant getOrderPlacedTime() {
        return orderPlacedTime;
    }

    public void setOrderPlacedTime(Instant orderPlacedTime) {
        this.orderPlacedTime = orderPlacedTime;
    }

    public OrderStatus getOrderStatus() {
        return OrderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        OrderStatus = orderStatus;
    }
}
