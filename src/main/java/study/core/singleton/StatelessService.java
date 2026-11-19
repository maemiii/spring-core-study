package study.core.singleton;

public class StatelessService {

    public int order(String customerName, int price) {
        System.out.println(customerName + " 주문 금액 : " + price);
        return price;
    }
}
