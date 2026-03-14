package org.example;

import java.util.Objects;

public class Money {

    private double balance;
    private final double amount;
    String currency;

    public Money(double balance, double amount,  String currency) {
        this.balance = balance;
        this.amount = amount;
        this.currency = currency;
    }

    public Money(double balance, double amount) {
        this.balance = balance;
        this.amount =  amount;
        this.currency = "USD";
    }

    public double getAmount() {
        return amount;
    }

    public double getBalance() {
        return balance;
    }

    public void addMoney(Money money) {
        this.balance += money.getAmount();
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Money money = (Money) o;
        return Double.compare(money.amount, amount) == 0 &&
                Objects.equals(currency, money.currency);
    }


}
