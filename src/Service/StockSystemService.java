package Service;

import Entity.Order;
import Entity.User;

//Main controller/service for all APIs also this is abstraction between Main and core services.
public class StockSystemService {

    private final OrderManagementService orderService;
    private final UserService userService;

    StockSystemService(OrderManagementService orderService, UserService userService) {
        this.orderService=orderService;
        this.userService=userService;
    }

    public void dummyMethod(){

    }
    public void placeOrder(Order order) {
        orderService.placeOrder(order);
    }

    public void cancelOrder(Order order) {

    }

    public void updateOrder(String orderId, Order updatedOrder) {

    }

    public void addUserAccount(User user) {

    }

    public void deleteUserAccount(User user) {

    }
}
