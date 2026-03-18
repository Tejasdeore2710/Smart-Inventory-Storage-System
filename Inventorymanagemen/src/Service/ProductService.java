package Service;

import java.util.List;

import Model.Product;

public interface ProductService {

	public void updateProduct(Product product);
	public Product deleteProduct(long productId);
	public Product getProduct(long id);
	public List<Product> getAllProducts();
	public void addProduct(Product product);
}
