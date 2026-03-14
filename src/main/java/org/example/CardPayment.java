package org.example;

public class CardPayment  implements PaymentMethod {

    @Override
    public void pay(Money balance, Money amount) throws PaymentException {
        if (amount.getAmount() <= 25000) {
            balance.addMoney(amount);
            System.out.println("Оплата сумою " + amount.getAmount() + " пройшла!" +
                    " Поточний баланс: " + balance.getBalance());
        }  else {
            throw new PaymentException("Відмова! Сума занадто велика для транзакції");
        }
    }

}
