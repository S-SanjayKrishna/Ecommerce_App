package Ecommerce_App;

import java.util.List;

public class Order {
    private int orderId;
    private int customerId;
    private List<Product> items;
    private int status; 
    private int trackingId;

    public Order(int orderId, int customerId, List<Product> items){
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.status = 0; 
        this.trackingId = 0; 
    }

    public int getOrderId(){
        return orderId;
    }

    public int getCustomerId(){
        return customerId;
    }

    public int getStatus(){
        return status;
    }

    public int getTrackingId(){
        return trackingId;
    }

    public List<Product> getItems(){
        return items;
    }
    
    public void placeOrder(){
        this.status = 1; 
    }

    public void cancelOrder(){
        this.status = 2; 
    }

    public void returnOrder(){
        this.status = 3; 
    }

}
