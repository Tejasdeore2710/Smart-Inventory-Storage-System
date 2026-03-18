package Model;

import java.util.List;

public class Order {
    private long orderId;
    private long userId;
    private List<Product> products;
    private double totalAmount;
	public long getOrderId() {
		return orderId;
	}
	public void setOrderId(long orderId) {
		this.orderId = orderId;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public List<Product> getProducts() {
		return products;
	}
	public void setProducts(List<Product> products) {
		this.products = products;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Order(long orderId, long userId, List<Product> products, double totalAmount) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.products = products;
		this.totalAmount = totalAmount;
	}
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public void display() {
        System.out.println("Order ID: " + orderId);
        System.out.println("User ID: " + userId);
        System.out.println("Total Amount: " + totalAmount);

        if (products != null) {
            for (Product p : products) {
                System.out.println("---- Product ----");
                p.display();
            }
        }
    }

    
}
