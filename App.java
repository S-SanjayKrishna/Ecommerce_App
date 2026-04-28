package Ecommerce_App;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Laptop", "Electronics", 2000.00, 10, 501));
        products.add(new Product(2, "Smartphone", "Electronics", 650.00, 15, 502));
        products.add(new Product(3, "Headphones", "Electronics", 120.00, 20, 503));
        products.add(new Product(4, "Bag", "Travel", 85.00, 25, 504));

        Cart cart = new Cart(1, 101);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ecommerce App");
        System.out.println();

        while (true){
            displayProducts(products);
            System.out.print("Enter Product ID to add to cart (0 to checkout): ");
            int choice = scanner.nextInt();

            if (choice == 0) {
                break;
            }

            Product selectedProduct = findProductById(products, choice);
            if (selectedProduct == null) {
                System.out.println("Invalid product ID. Please try again.\n");
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();
            if (quantity <= 0) {
                System.out.println("Quantity must be at least 1.\n");
                continue;
            }

            cart.addItem(selectedProduct, quantity);
            System.out.printf("Added %d x %s to cart. Cart total: Rs.%.2f\n\n", quantity, selectedProduct.getName(), cart.getTotalAmount());
        }

        if (cart.getItems().isEmpty()) {
            System.out.println("Your cart is empty. Thank you for visiting.");
            return;
        }

        System.out.println("\nReview your cart:");
        System.out.println();
        for (Product product : cart.getItems()) {
            product.getDetails();
            System.out.println();
        }
        System.out.printf("Cart Total: Rs.%.2f\n", cart.getTotalAmount());

        System.out.print("place the order? (yes/no): ");
        String placeOrder = scanner.next();
        if (!placeOrder.equals("yes")) {
            System.out.println("Order cancelled.");
            return;
        }

        Order order = new Order(1, cart.getCustomerId(), cart.getItems());
        order.placeOrder();
        System.out.println("Order placed successfully. Order ID: " + order.getOrderId());

        Payment payment = new Payment(1, order.getOrderId(), cart.getTotalAmount(), 1);
        payment.processPayment();
        payment.verifyTransaction();

        Shipment shipment = new Shipment(1, order.getOrderId(), "30-04-2026");
        shipment.updateStatus(1);
        System.out.println("\nShipment details:");
        shipment.getTracking();
    }

    private static void displayProducts(List<Product> products) {
        System.out.println("Available Products:");
        System.out.println();
        for (Product product : products) {
            System.out.printf("ID: %d | Name: %s | Category: %s | Price: Rs.%.2f | Stock: %d\n",
                    product.getProductId(), product.getName(), product.getCategory(), product.getPrice(), product.getStock());
        }
        System.out.println();
    }

    private static Product findProductById(List<Product> products, int id) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                return product;
            }
        }
        return null;
    }
}
