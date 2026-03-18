package Utility;

import java.io.*;
import java.util.*;

import Model.*;
import Service.*;

public class MenuUtil {

    private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    private ProductService productService = new ProductServiceImpl();
    private OrderService orderService = new OrderServiceImpl();
    private SupplierService supplierService = new SupplierServiceImpl();

    private List<User> users = new ArrayList<>();
    private static long orderCounter = 1;

    // ================= MAIN MENU =================
    public void showMainMenu() throws Exception {
        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Admin Login");
            System.out.println("2. User Login");
            System.out.println("3. Supplier Login");
            System.out.println("4. Register User");
            System.out.println("5. Register Supplier");
            System.out.println("6. Exit");
            System.out.println("Enter Choice:-");
            int ch = Integer.parseInt(br.readLine());

            switch (ch) {
                case 1: adminPanel(); break;
                case 2: userLogin(); break;
                case 3: supplierLogin(); break;
                case 4: registerUser(); break;
                case 5: registerSupplier(); break;
                case 6: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // ================= ADMIN PANEL =================
    private void adminPanel() throws Exception {
        while (true) {
            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("1. View Products");
            
            System.out.println("2. View Orders");
            System.out.println("3. View Suppliers");
            System.out.println("4. Back");
            System.out.println("Enter Choice:-");
            int ch = Integer.parseInt(br.readLine());

            switch (ch) {
                case 1: viewAllProducts(); break;
                
                case 5: viewOrders(); break;
                case 6: viewSuppliers(); break;
                case 7: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // ================= USER LOGIN =================
    private void userLogin() throws Exception {
        System.out.print("Enter User ID: ");
        long userId = Long.parseLong(br.readLine());

        if (!userExists(userId)) {
            System.out.println("User not found!");
            return;
        }

        userPanel(userId);
    }

    // ================= USER PANEL =================
    private void userPanel(long userId) throws Exception {
        while (true) {
            System.out.println("\n===== USER PANEL =====");
            System.out.println("1. View Products");
            System.out.println("2. Buy Product");
            System.out.println("3. View My Orders");
            System.out.println("4. Back");

            System.out.println("Enter Choice:-");
            int ch = Integer.parseInt(br.readLine());

            switch (ch) {
                case 1: viewAllProducts(); break;
                case 2: buyProduct(userId); break;
                case 3: viewUserOrders(userId); break;
                case 4: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // ================= SUPPLIER LOGIN =================
    private void supplierLogin() throws Exception {
        System.out.print("Enter Supplier ID: ");
        long supplierId = Long.parseLong(br.readLine());

        if (supplierService.getAllSuppliers().stream().noneMatch(s -> s.getId() == supplierId)) {
            System.out.println("Supplier not found!");
            return;
        }

        supplierPanel(supplierId);
    }

    // ================= SUPPLIER PANEL =================
    private void supplierPanel(long supplierId) throws Exception {
        while (true) {
            System.out.println("\n===== SUPPLIER PANEL =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update My Product");
            System.out.println("3. Delete My Product");
            System.out.println("4. View My Products");
            System.out.println("5. Back");
            System.out.println("Enter Choice:-");
            int ch = Integer.parseInt(br.readLine());

            switch (ch) {
                case 1: addProduct(supplierId); break;
                case 2: updateMyProduct(supplierId); break;
                case 3: deleteMyProduct(supplierId); break;
                case 4: viewSupplierProducts(supplierId); break;
                case 5: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // ================= REGISTER =================
    private void registerUser() throws Exception {
        User u = new User();
        System.out.print("Enter ID: ");
        u.setId(Long.parseLong(br.readLine()));
        System.out.print("Enter Name: ");
        u.setName(br.readLine());
        users.add(u);
        System.out.println("User Registered!");
    }

    private void registerSupplier() throws Exception {
        Supplier s = new Supplier();
        System.out.print("Enter ID: ");
        s.setId(Long.parseLong(br.readLine()));
        System.out.print("Enter Name: ");
        s.setName(br.readLine());
        System.out.print("Enter Contact: ");
        s.setContact(br.readLine());
        System.out.print("Enter Address: ");
        s.setAddress(br.readLine());
        supplierService.addSupplier(s);
    }

    // ================= PRODUCT =================
    private void addProduct(long supplierId) throws Exception {
        Product p = new Product();
        System.out.print("Enter ID: ");
        p.setId(Long.parseLong(br.readLine()));
        System.out.print("Enter Name: ");
        p.setName(br.readLine());
        System.out.print("Enter Price: ");
        p.setPrice(Double.parseDouble(br.readLine()));
        System.out.print("Enter Quantity: ");
        p.setQuantity(Integer.parseInt(br.readLine()));
        p.setSupplierId(supplierId);
        productService.addProduct(p);
        System.out.println("Product Added!");
    }

    private void addProductByAdmin() throws Exception {
        System.out.print("Enter Supplier ID: ");
        long sid = Long.parseLong(br.readLine());
        addProduct(sid);
    }

    private void updateProduct() throws Exception {
        System.out.print("Enter Product ID: ");
        long id = Long.parseLong(br.readLine());

        Product p = productService.getProduct(id);
        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter Name: ");
        p.setName(br.readLine());
        System.out.print("Enter Price: ");
        p.setPrice(Double.parseDouble(br.readLine()));
        System.out.print("Enter Quantity: ");
        p.setQuantity(Integer.parseInt(br.readLine()));

        productService.updateProduct(p);
        System.out.println("Updated!");
    }

    private void updateMyProduct(long supplierId) throws Exception {
        System.out.print("Enter Product ID: ");
        long id = Long.parseLong(br.readLine());

        Product p = productService.getProduct(id);

        if (p == null || p.getSupplierId() != supplierId) {
            System.out.println("Unauthorized!");
            return;
        }

        updateProduct();
    }

    private void deleteProduct() throws Exception {
        System.out.print("Enter Product ID: ");
        long id = Long.parseLong(br.readLine());
        productService.deleteProduct(id);
        System.out.println("Deleted!");
    }

    private void deleteMyProduct(long supplierId) throws Exception {
        System.out.print("Enter Product ID: ");
        long id = Long.parseLong(br.readLine());

        Product p = productService.getProduct(id);

        if (p == null || p.getSupplierId() != supplierId) {
            System.out.println("Unauthorized!");
            return;
        }

        productService.deleteProduct(id);
        System.out.println("Deleted!");
    }

    // ================= ORDER =================
    private void buyProduct(long userId) throws Exception {

        System.out.print("Enter Product ID: ");
        long id = Long.parseLong(br.readLine());

        Product p = productService.getProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int qty = Integer.parseInt(br.readLine());

        if (p.getQuantity() < qty) {
            System.out.println("Not enough stock!");
            return;
        }

        p.setQuantity(p.getQuantity() - qty);
        productService.updateProduct(p);

        Order o = new Order();
        o.setOrderId(orderCounter++);
        o.setUserId(userId);

        List<Product> list = new ArrayList<>();
        list.add(new Product(p.getId(), p.getName(), p.getPrice(), qty, p.getSupplierId()));

        o.setProducts(list);
        o.setTotalAmount(p.getPrice() * qty);

        orderService.placeOrder(o);

        System.out.println("Order placed successfully!");
    }

    private void viewUserOrders(long userId) {
        for (Order o : orderService.getAllOrders()) {
            if (o.getUserId() == userId)
                o.display();
        }
    }

    // ================= VIEW =================
    private void viewAllProducts() {
        for (Product p : productService.getAllProducts())
            p.display();
    }

    private void viewSupplierProducts(long sid) {
        for (Product p : productService.getAllProducts())
            if (p.getSupplierId() == sid)
                p.display();
    }

    private void viewOrders() {
        for (Order o : orderService.getAllOrders())
            o.display();
    }

    private void viewSuppliers() {
        for (Supplier s : supplierService.getAllSuppliers())
            s.display();
    }

    private boolean userExists(long id) {
        for (User u : users) {
            if (u.getId() == id)
                return true;
        }
        return false;
    }
}