package Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Dao.SupplierDao;
import Model.Supplier;

public class SupplierServiceImpl implements SupplierService {

    
    @Override
    public void addSupplier(Supplier supplier) {
        SupplierDao.supplierMap.put(supplier.getId(), supplier);
        System.out.println("Supplier Added!");
    }

    public void updateSupplier(Supplier supplier) {
    	SupplierDao.supplierMap.put(supplier.getId(), supplier);
    }

    @Override
    public List<Supplier> getAllSuppliers() {
        return new ArrayList<>(SupplierDao.supplierMap.values());
    }

   
    public Supplier getSupplierById(long id) {
        return SupplierDao.supplierMap.get(id);
    }

 
    public Supplier deleteSupplier(long id) {
        return SupplierDao.supplierMap.remove(id);
    }
}