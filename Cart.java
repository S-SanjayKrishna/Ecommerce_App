package Ecommerce_App;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private int cartId;
    private int customerId;
    private List<Product> items;
    private double totalAmount;

    public Cart(int cartId, int customerId){
        this.cartId = cartId;
        this.customerId = customerId;
        this.items = new ArrayList<>();
        this.totalAmount = 0.0;
    }

    public int getCartId(){
        return this.cartId;
    }

    public int getCustomerId(){
        return this.customerId;
    }

    public double getTotalAmount(){
        return this.totalAmount;
    }

    public List<Product> getItems(){
        return this.items;
    }

    public void addItem(Product product, int quantity){
        if(product.getStock() >= quantity){
            items.add(product);
            totalAmount += product.getPrice() * quantity;
            product.updateStock(quantity);
        }
        else{
            System.out.println("Stock over for " + product.getName());
        }
    }

    public void removeItem(Product product){
        if(items.remove(product)){
            totalAmount -= product.getPrice();
            product.updateStock(-1);
        }
    }
    public int calculateCost(){
        int cost = 0;
        for(Product product : items){
            cost += product.getPrice();
        }
        return cost;
    }

    public void clearCart(){
        for(Product product : items){
            product.updateStock(-1);
        }
        items.clear();
        totalAmount = 0.0;
    }

    


}
