package org.example;
import java.util.logging.Logger;
abstract class OrderProcessorTemplate {
    private static final Logger log = Logger.getLogger(OrderProcessorTemplate.class.getName());

    public final void process(Order order, PaymentMethod paymentMethod) {
        log.info("Starting order processing for order: " + order.getOrderId());

        try {
            validate(order);
            Money total = calculateTotal(order);
            fraudCheck(order);
            completeOrder(order);

        } catch (FraudCheckFailedException e) {
            log.warning("Fraud check failed for order " + order.getOrderId() + ": " + e.getMessage());
            throw e; // Прокидаємо далі

        }
    }

    protected void validate(Order order) {
        if (order.getItems() == null || order.getItems().length == 0) {
            throw new IllegalStateException("Замовлення не може бути порожнім");
        }
    }

    protected abstract Money calculateTotal(Order order);

    protected abstract void fraudCheck(Order order) throws FraudCheckFailedException;

    protected void processPayment(Money total, Money amount, PaymentMethod paymentMethod) throws Exception {
        paymentMethod.pay(total, amount);
    }

    protected void completeOrder(Order order) {
        order.changeStatus(OrderStatus.PAID);
        log.info("Order " + order.getOrderId() + " status successfully changed to PAID");
    }
}
