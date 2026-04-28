package Ecommerce_App;

public class Shipment {
    private int shipmentId;
    private int orderId;
    private String estimatedDeliveryDate;
    private int status; 
    private String carrier;
    public Shipment(int shipmentId, int orderId, String estimatedDeliveryDate){
        this.shipmentId = shipmentId;
        this.orderId = orderId;
        this.estimatedDeliveryDate = estimatedDeliveryDate;
        this.status = 0; 
        this.carrier = "Amazon";
    }   
    public int getShipmentId(){
        return shipmentId;
    }
    public int getOrderId(){
        return orderId;
    }   
    public String getEstimatedDeliveryDate(){
        return estimatedDeliveryDate;
    }   
    public int getStatus(){
        return status;
    }
    public String getCarrier(){
        return carrier;
    }
    public void updateStatus(int newStatus){
        this.status = newStatus;
    }
    public void getTracking(){
        System.out.println("Shipment ID: " + shipmentId);
        System.out.println("Order ID: " + orderId);
        System.out.println("Estimated Delivery Date: " + estimatedDeliveryDate);
        System.out.println("Status: " + status);
        System.out.println("Carrier: " + carrier);
    }

    public void markDelivered(){
        this.status = 2; 
    }
}
