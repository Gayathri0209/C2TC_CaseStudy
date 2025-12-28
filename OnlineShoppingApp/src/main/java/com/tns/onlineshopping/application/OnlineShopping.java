package com.tns.onlineshopping.application;

import com.tns.onlineshopping.entities.*;
import com.tns.onlineshopping.services.*;

import java.util.*;

public class OnlineShopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Shared repository and services
        Repository repo = new Repository();
        ProductService productService = new ProductService(repo);
        OrderService orderService = new OrderService(repo, productService);
        CustomerService customerService = new CustomerService(repo, productService);
        AdminService adminService = new AdminService(repo);

        boolean running = true;
        while (running) {
            System.out.println("1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int topChoice = readInt(sc);
            System.out.println();

            switch (topChoice) {
                case 1:
                    adminMenu(sc, productService, adminService, orderService, repo);
                    break;
                case 2:
                    customerMenu(sc, productService, customerService, orderService, repo);
                    break;
                case 3:
                    System.out.println("Exiting...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
            System.out.println();
        }
        sc.close();
    }


    // ------------------------- ADMIN MENU -------------------------
    private static void adminMenu(Scanner sc, ProductService productService, AdminService adminService,
                                  OrderService orderService, Repository repo) {

        boolean inAdmin = true;

        while (inAdmin) {
            System.out.println("Admin Menu:");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. View Products");
            System.out.println("4. Create Admin");
            System.out.println("5. View Admins");
            System.out.println("6. Update Order Status");
            System.out.println("7. View Orders");
            System.out.println("8. Return");
            System.out.print("Choose an option: ");
            int choice = readInt(sc);

            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID: ");
                    int pid = readInt(sc);
                    System.out.print("Enter Product Name: ");
                    String pname = readLine(sc);
                    System.out.print("Enter Product Price: ");
                    double price = readDouble(sc);
                    System.out.print("Enter Stock Quantity: ");
                    int stock = readInt(sc);

                    Product p = new Product(pid, pname, price, stock);
                    System.out.println(productService.addProduct(p)
                            ? "Product added successfully!"
                            : "Product ID already exists!");
                    break;

                case 2:
                    System.out.print("Enter Product ID to remove: ");
                    int rid = readInt(sc);
                    System.out.println(productService.removeProduct(rid)
                            ? "Product removed."
                            : "Product not found.");
                    break;

                case 3:
                    System.out.println("Products:");
                    for (Product prod : productService.listProducts()) System.out.println(prod);
                    break;

                case 4:
                    System.out.print("Enter Admin ID: ");
                    int aid = readInt(sc);
                    System.out.print("Enter Username: ");
                    String aname = readLine(sc);
                    System.out.print("Enter Email: ");
                    String aemail = readLine(sc);
                    Admin admin = new Admin(aid, aname, aemail);

                    System.out.println(adminService.createAdmin(admin)
                            ? "Admin created successfully!"
                            : "Admin ID already exists!");
                    break;

                case 5:
                    System.out.println("Admins:");
                    for (Admin adm : adminService.listAdmins()) System.out.println(adm);
                    break;

                case 6:
                    System.out.print("Enter Order ID: ");
                    int oid = readInt(sc);
                    System.out.print("Enter new status (Completed/Delivered/Cancelled): ");
                    String newStatus = readLine(sc);
                    System.out.println(orderService.updateOrderStatus(oid, newStatus)
                            ? "Order status updated."
                            : "Failed to update order status.");
                    break;

                case 7:
                    System.out.println("Orders:");
                    for (Order o : orderService.listAllOrders()) {
                        Customer c = repo.getCustomers().get(o.getCustomerId());
                        String cname = (c != null ? c.getUsername() : ("CustomerId:" + o.getCustomerId()));
                        System.out.println("Order ID: " + o.getOrderId() + ", Customer: " + cname + ", Status: " + o.getStatus());

                        for (ProductQuantityPair pqp : o.getItems()) {
                            System.out.println("Product: " + pqp.getProductName() + ", Quantity: " + pqp.getQuantity());
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting Admin Menu...");
                    inAdmin = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
            System.out.println();
        }
    }


    // ------------------------- CUSTOMER MENU -------------------------
    private static void customerMenu(Scanner sc, ProductService productService, CustomerService customerService,
                                     OrderService orderService, Repository repo) {

        boolean inCustomer = true;

        while (inCustomer) {
            System.out.println("Customer Menu:");
            System.out.println("1. Create Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Place Order");
            System.out.println("4. View Orders");
            System.out.println("5. View Products");
            System.out.println("6. Return");
            System.out.print("Choose an option: ");
            int choice = readInt(sc);

            switch (choice) {
                case 1:
                    System.out.print("Enter User ID: ");
                    int uid = readInt(sc);
                    System.out.print("Enter Username: ");
                    String uname = readLine(sc);
                    System.out.print("Enter Email: ");
                    String uemail = readLine(sc);
                    System.out.print("Enter Address: ");
                    String addr = readLine(sc);

                    Customer cust = new Customer(uid, uname, uemail, addr);
                    System.out.println(customerService.createCustomer(cust)
                            ? "Customer created successfully!"
                            : "Customer ID already exists!");
                    break;

                case 2:
                    System.out.println("Customers:");
                    for (Customer c : customerService.listCustomers()) System.out.println(c);
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    int cid = readInt(sc);

                    if (repo.getCustomers().get(cid) == null) {
                        System.out.println("Customer not found.");
                        break;
                    }

                    Map<Integer, Integer> orderMap = new LinkedHashMap<>();

                    while (true) {
                        System.out.print("Enter Product ID (or -1 to finish): ");
                        int prodId = readInt(sc);

                        if (prodId == -1) break;

                        Product pp = productService.getProduct(prodId);
                        if (pp == null) {
                            System.out.println("Product not found.");
                            continue;
                        }

                        System.out.print("Enter quantity: ");
                        int q = readInt(sc);

                        if (q <= 0) {
                            System.out.println("Quantity must be > 0.");
                            continue;
                        }

                        orderMap.put(prodId, orderMap.getOrDefault(prodId, 0) + q);
                    }

                    if (orderMap.isEmpty()) {
                        System.out.println("No items selected.");
                        break;
                    }

                    int res = orderService.createOrder(cid, orderMap);

                    if (res > 0)
                        System.out.println("Order placed successfully!");
                    else
                        System.out.println("Order failed. Code: " + res);
                    break;

                case 4:
                    System.out.print("Enter Customer ID: ");
                    int custId = readInt(sc);
                    List<Order> list = orderService.listOrdersForCustomer(custId);

                    System.out.println("Orders:");
                    if (list.isEmpty()) System.out.println("No orders found.");
                    else {
                        for (Order o : list) {
                            System.out.println("Order ID: " + o.getOrderId() + ", Status: " + o.getStatus());
                            for (ProductQuantityPair pq : o.getItems()) {
                                System.out.println("Product: " + pq.getProductName() + ", Quantity: " + pq.getQuantity());
                            }
                        }
                    }
                    break;

                case 5:
                    System.out.println("Products:");
                    for (Product prod : productService.listProducts()) System.out.println(prod);
                    break;

                case 6:
                    System.out.println("Exiting Customer Menu...");
                    inCustomer = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
            System.out.println();
        }
    }


    // ------------------------- INPUT HELPERS -------------------------
    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Please enter a number: ");
        }
        int v = sc.nextInt();
        sc.nextLine();
        return v;
    }

    private static double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            sc.nextLine();
            System.out.print("Please enter a valid number: ");
        }
        double v = sc.nextDouble();
        sc.nextLine();
        return v;
    }

    private static String readLine(Scanner sc) {
        return sc.nextLine().trim();
    }
}
