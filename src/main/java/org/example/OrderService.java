package org.example;

public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderProcessorTemplate orderProcessor;

    public OrderService(OrderRepository orderRepository, OrderProcessorTemplate orderProcessor) {
        this.orderRepository = orderRepository;
        this.orderProcessor = orderProcessor;
    }

    public void processOrderById(String id, PaymentMethod paymentMethod) {
        System.out.println("Обробку замовлення ID: " + id);
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Помилка! Замовлення з ID '" + id + "' не знайдено в базі!"));
        orderProcessor.process(order, paymentMethod);
    }
}
