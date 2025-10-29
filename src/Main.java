import java.util.*;

// Base Product class (Encapsulation)
class Product {
    private int id;
    private String name;
    private double price;

    // Constructor
    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    // Display product info
    public void displayProduct() {
        System.out.println("ID: " + id + ", Name: " + name + ", Price: " + price);
    }
}

// Customer class (Encapsulation)
class Customer {
    private int id;
    private String name;
    private String email;

    // Constructor
    public Customer(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    // Display customer info
    public void displayCustomer() {
        System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email);
    }
}

// OrderItem class to store product + quantity
class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    public void displayItem() {
        System.out.println(product.getName() + " x " + quantity + " = " + getTotalPrice());
    }
}

// Abstract Payment class (Abstraction)
abstract class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    abstract void processPayment();
}

// Credit Card Payment (Polymorphism)
class CreditCardPayment extends Payment {
    CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}

// Cash on Delivery Payment (Polymorphism)
class CashOnDeliveryPayment extends Payment {
    CashOnDeliveryPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Payment of " + amount + " will be made on delivery (Cash).");
    }
}

// Order class
class Order {
    private Customer customer;
    private List<OrderItem> items = new ArrayList<>();
    private double discountPercent = 0.0;

    public Order(Customer customer) {
        this.customer = customer;
    }

    // Add item to order
    public void addItem(Product product, int qty) {
        items.add(new OrderItem(product, qty));
    }

    // Apply discount
    public void applyDiscount(double percent) {
        this.discountPercent = percent;
    }

    // Calculate total
    public double getTotal() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.getTotalPrice();
        }
        return sum * (1 - discountPercent / 100.0);
    }

    // Display order
    public void displayOrder() {
        System.out.println("\nOrder Summary for Customer: " + customer.getName());
        for (OrderItem item : items) {
            item.displayItem();
        }
        System.out.println("Discount: " + discountPercent + "%");
        System.out.println("Total Amount: " + getTotal());
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Product> productList = new ArrayList<>();
        List<Customer> customerList = new ArrayList<>();
        List<Order> orderList = new ArrayList<>();

        boolean running = true;

        while (running) {
            System.out.println("\n--- Business Owner Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. Add Customer");
            System.out.println("3. Create Order");
            System.out.println("4. View All Products");
            System.out.println("5. View All Customers");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    // Add new product
                    System.out.print("Enter Product ID: ");
                    int pid = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Product Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble(); sc.nextLine();
                    productList.add(new Product(pid, pname, price));
                    System.out.println("Product added successfully.");
                    break;

                case 2:
                    // Add new customer
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Enter Customer Email: ");
                    String cemail = sc.nextLine();
                    customerList.add(new Customer(cid, cname, cemail));
                    System.out.println("Customer added successfully.");
                    break;

                case 3:
                    // Create new order
                    if (customerList.isEmpty() || productList.isEmpty()) {
                        System.out.println("Add at least one customer and one product first.");
                        break;
                    }

                    // Select customer
                    System.out.println("Select Customer by ID:");
                    for (Customer c : customerList) {
                        c.displayCustomer();
                    }
                    int selectedCid = sc.nextInt(); sc.nextLine();
                    Customer orderCustomer = null;
                    for (Customer c : customerList) {
                        if (c.getId() == selectedCid) {
                            orderCustomer = c;
                            break;
                        }
                    }
                    if (orderCustomer == null) {
                        System.out.println("Invalid Customer ID.");
                        break;
                    }

                    Order order = new Order(orderCustomer);

                    // Add products to order
                    boolean addingProducts = true;
                    while (addingProducts) {
                        System.out.println("Select Product by ID:");
                        for (Product p : productList) {
                            p.displayProduct();
                        }
                        int selectedPid = sc.nextInt(); sc.nextLine();
                        Product selectedProduct = null;
                        for (Product p : productList) {
                            if (p.getId() == selectedPid) {
                                selectedProduct = p;
                                break;
                            }
                        }
                        if (selectedProduct == null) {
                            System.out.println("Invalid Product ID.");
                            continue;
                        }
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt(); sc.nextLine();
                        order.addItem(selectedProduct, qty);

                        System.out.print("Add more products? (yes/no): ");
                        String more = sc.nextLine();
                        if (!more.equalsIgnoreCase("yes")) addingProducts = false;
                    }

                    // Apply discount
                    System.out.print("Enter discount percentage (0 if none): ");
                    double disc = sc.nextDouble(); sc.nextLine();
                    order.applyDiscount(disc);

                    // Display order summary
                    order.displayOrder();

                    // Choose payment
                    System.out.print("Choose Payment (1 = Credit Card, 2 = Cash): ");
                    int payChoice = sc.nextInt(); sc.nextLine();
                    Payment payment;
                    if (payChoice == 1) payment = new CreditCardPayment(order.getTotal());
                    else payment = new CashOnDeliveryPayment(order.getTotal());

                    payment.processPayment();
                    orderList.add(order);
                    break;

                case 4:
                    System.out.println("\n--- All Products ---");
                    for (Product p : productList) p.displayProduct();
                    break;

                case 5:
                    System.out.println("\n--- All Customers ---");
                    for (Customer c : customerList) c.displayCustomer();
                    break;

                case 6:
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        sc.close();
    }
}
