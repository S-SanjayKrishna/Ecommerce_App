package Ecommerce_App;

import java.util.List;
import java.util.ArrayList;
import Ecommerce_App.Cart;
import Ecommerce_App.Order; 
import Ecommerce_App.Shipment;

public class Payment {
    private int paymentId;
    private int orderId;
    private int paymentMethod; 
    private double amount;
    private int status;
    private String gateway;

    public Payment(int paymentId, int orderId, double amount, int paymentMethod){
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public int getPaymentId(){
        return paymentId;
    }

    public int getOrderId(){
        return orderId;
    }

    public double getAmount(){
        return amount;
    }

    public int getPaymentMethod(){
        return paymentMethod;
    }   
    
    public int getStatus(){
        return status;
    }

    public String getGateway(){
        return gateway;
    }

    public void processPayment(){
        this.status = 1; 
        this.gateway = "SampleGateway";
    }

    public void refundPayment(){
        this.status = 2; 
    }
    
    public void verifyTransaction(){
        if(this.status == 1){
            System.out.println("Payment successful for Order ID: " + orderId);
        }
        else if(this.status == 2){
            System.out.println("Payment refunded for Order ID: " + orderId);
        }
        else{
            System.out.println("Payment pending for Order ID: " + orderId);
        }
    }

}
