package Model;

public class Product {

	private long id;
	private String name;
	private double price;
	private int quantity;
	private long supplierId;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public long getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(long supplierId) {
		this.supplierId = supplierId;
	}

	public Product(long id, String name, double price, int quantity, long supplierId) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		this.supplierId = supplierId;
	}

	public void display() {
		System.out.println("-------------------------------------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Supplier ID: " + supplierId);
        System.out.println("-------------------------------------");
    }
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

}
