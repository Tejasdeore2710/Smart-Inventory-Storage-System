package Service;

import Model.Order;

import java.util.ArrayList;
import java.util.List;

import Dao.*;
public class OrderServiceImpl implements OrderService {

	
	public void placeOrder(Order order) {
        OrderDao.orderMap.put(order.getOrderId(), order);
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(OrderDao.orderMap.values());
    }
}
