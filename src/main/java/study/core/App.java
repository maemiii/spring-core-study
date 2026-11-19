package study.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.core.discount.DiscountPolicy;
import study.core.member.Grade;
import study.core.member.Member;
import study.core.member.MemberService;
import study.core.order.Order;
import study.core.order.OrderService;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        ApplicationContext context2 = new AnnotationConfigApplicationContext(DuplicateDiscountConfig.class);

        MemberService memberService = context.getBean("memberService", MemberService.class);
        OrderService orderService = context.getBean("orderService", OrderService.class);
        DiscountPolicy discountPolicy = context2.getBean("rateDiscountPolicy", DiscountPolicy.class);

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
