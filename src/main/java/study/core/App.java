package study.core;

import study.core.discount.DiscountPolicy;
import study.core.discount.FixDiscountPolicy;
import study.core.member.*;
import study.core.order.Order;
import study.core.order.OrderService;
import study.core.order.OrderServiceImpl;

public class App {
    public static void main(String[] args) {
        AppConfig config = new AppConfig();

        MemberService memberService = config.memberService();
        OrderService orderService = config.orderService();

        Member member = new Member(1L, "Kim", Grade.VIP);
        memberService.join(member);
        Order keyboard = orderService.createOrder(member.getId(), "키보드", 20000);

        System.out.println("주문 회원: " + memberService.findMember(keyboard.getMemberId()).getName());
        System.out.println("상품 이름: " + keyboard.getItemName());
        System.out.println("상품 가격: " + keyboard.getItemPrice());
        System.out.println("할인 금액: " + keyboard.getDiscountPrice());
        System.out.println("최종 결제 금액: " + keyboard.calculatePrice());

    }
}
