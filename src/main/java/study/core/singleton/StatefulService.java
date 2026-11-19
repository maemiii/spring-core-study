package study.core.singleton;

public class StatefulService {
    private int price;

    public void order(String customerName, int price) {
        System.out.println(customerName + " 주문 금액 : " + price);
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
