package Service;

import java.util.ArrayList;
import java.util.List;

import Dao.ProductDao;
import Model.Product;

public class ProductServiceImpl implements ProductService {

	public void addProduct(Product product) {
        ProductDao.productMap.put(product.getId(), product);
    }

    public void updateProduct(Product product) {
    	ProductDao.productMap.put(product.getId(), product);
    }

    public Product deleteProduct(long productId) {
    	return ProductDao.productMap.remove(productId);
    }

    public Product getProduct(long id) {
        return ProductDao.productMap.get(id);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(ProductDao.productMap.values());
    }

	

	
}
