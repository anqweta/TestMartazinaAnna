package org.example;

public interface PaymentMethod {
    void pay(Money balance, Money amount) throws Exception;
}
