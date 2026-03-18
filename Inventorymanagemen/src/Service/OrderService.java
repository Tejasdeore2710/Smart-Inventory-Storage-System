package Service;

import java.util.List;

import Model.Order;

public interface OrderService {

	public void placeOrder(Order order);
	public List<Order> getAllOrders();
}
