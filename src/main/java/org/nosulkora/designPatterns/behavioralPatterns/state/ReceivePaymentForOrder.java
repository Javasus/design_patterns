package org.nosulkora.designPatterns.behavioralPatterns.state;

public class ReceivePaymentForOrder implements Activity {
    @Override
    public void justDoIt() {
        System.out.println("Курьер ожидает оплаты за доставку заказа!");
    }
}
