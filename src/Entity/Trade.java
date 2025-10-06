package Entity;

import java.time.Instant;

public class Trade {

    private String tradeId;
    private String buyOrderId;
    private String sellOrderId;
    private String stockSymbol;
    private Long quantity;
    private Long price;
    private Instant tradeExecuted;

    public Trade(String buyOrderId, String sellOrderId, String stockSymbol, Long quantity, Long price, Instant tradeExecuted) {
        this.buyOrderId = buyOrderId;
        this.sellOrderId = sellOrderId;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
        this.tradeExecuted = tradeExecuted;
    }

    public String getTradeId() {
        return tradeId;
    }

    public void setTradeId(String tradeId) {
        this.tradeId = tradeId;
    }

    public String getBuyOrderId() {
        return buyOrderId;
    }

    public void setBuyOrderId(String buyOrderId) {
        this.buyOrderId = buyOrderId;
    }

    public String getSellOrderId() {
        return sellOrderId;
    }

    public void setSellOrderId(String sellOrderId) {
        this.sellOrderId = sellOrderId;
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

    public Instant getTradeExecuted() {
        return tradeExecuted;
    }

    public void setTradeExecuted(Instant tradeExecuted) {
        this.tradeExecuted = tradeExecuted;
    }
}
