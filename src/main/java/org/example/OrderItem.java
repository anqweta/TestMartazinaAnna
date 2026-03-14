package org.example;

public class OrderItem {

    int id;
    String productName;
    double price;
    int quantity;

    public OrderItem(int id, String productName, double price, int quantity) {
        this.id = id;
        this.productName = productName;
        this.price = price;
        try {
            if ( quantity > 1 ||quantity < 5) {
                this.quantity = quantity;
            }
        } catch (Exception _) {
            System.out.println("Неможлива кількість товарів!");
        }
    }

}
