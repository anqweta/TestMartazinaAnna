package org.example;

public class BankTransferPayment implements PaymentMethod {

    private static final double COMMISSION_RATE = 0.015;

    @Override
    public void pay(Money balance, Money amount) throws PaymentException {
        double comission = amount.getAmount() * COMMISSION_RATE;
        double total = balance.getAmount() + comission + amount.getAmount();
        System.out.println("Оплата сумою " + amount.getAmount() + " пройшла! Комісія: "+ comission +
                " Поточний баланс: " + balance.getBalance());
    }

}
