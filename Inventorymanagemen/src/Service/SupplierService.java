package Service;

import java.util.List;

import Model.Supplier;

public interface SupplierService {

	void addSupplier(Supplier supplier);

    List<Supplier> getAllSuppliers();

    
}
