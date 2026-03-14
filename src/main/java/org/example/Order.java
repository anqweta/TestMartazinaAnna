package org.example;

import java.util.Arrays;

public class Order {

    int orderId = 0;
    OrderItem[] items;
    private OrderStatus orderStatus;

    public Order(int orderId, OrderItem[] items) {
        this.orderId = orderId;
        if (items != null) {
            this.items = Arrays.copyOf(items, items.length);
        } else {
            this.items = new OrderItem[0];
        }
        this.orderStatus = OrderStatus.valueOf(String.valueOf(OrderStatus.NEW));
    }

    public int getOrderId() {
        return orderId;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public OrderItem[] getItems() {
        return items;
    }

    public void changeStatus(OrderStatus newStatus) {
        if(valid(this.orderStatus, newStatus)) {
            this.orderStatus = newStatus;
        } else {
            throw new IllegalStateException(
                    "Неприпустимий перехід статусу з " + this.orderStatus + " у " + newStatus
            );
        }
    }

    private boolean valid(OrderStatus currentStatus, OrderStatus newStatus) {
        if (currentStatus == OrderStatus.NEW && newStatus == OrderStatus.PAID) {
            return true;
        }
        if (currentStatus == OrderStatus.PAID && newStatus == OrderStatus.DELIVERED) {
            return true;
        }
        if (currentStatus == OrderStatus.DELIVERED && newStatus == OrderStatus.RETURNED) {
            return true;
        }
        return false;
    }

}
