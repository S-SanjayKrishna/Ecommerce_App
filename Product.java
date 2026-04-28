package Ecommerce_App;

import java.util.List;
import java.util.ArrayList;
import Ecommerce_App.Cart;
import Ecommerce_App.Order; 
import Ecommerce_App.Shipment;

public class Product{
    private int productId;
    private String name;
    private String category;
    private double price;
    private int stock;
    private int sellerId;

    public Product(int productId, String name, String category, double price, int stock, int sellerId){
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.sellerId = sellerId;
    }

    public int getProductId(){
        return productId;
    }

    public String getName(){
        return name;
    }

    public String getCategory(){
        return category;
    }

    public double getPrice(){
        return price;
    }

    public int getStock(){
        return stock;
    }

    public int getSellerId(){
        return sellerId;
    }

    public void updateStock(int quantity){
        this.stock -= quantity;
    }

    public void applyDiscount(int percent){
        this.price -= (this.price * percent/100);
    }

    public void getDetails(){
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Price: Rs." + price);
        System.out.println("Stock: " + stock);
        System.out.println("Seller ID: " + sellerId);
    }

}
