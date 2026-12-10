package study.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.core.member.Grade;
import study.core.member.Member;
import study.core.member.MemberService;
import study.core.order.Order;
import study.core.order.OrderService;

public class AutowiredTest {
    AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AutoAppConfig.class);

    @AfterEach
    void clear() {
        context.close();
    }

    @Test
    void MemberService빈조회() {
        MemberService service = context.getBean(MemberService.class);
        Assertions.assertNotNull(service);
    }

    @Test
    void OrderService빈조회() {
        OrderService service = context.getBean(OrderService.class);
        Assertions.assertNotNull(service);
    }

    @Test
    void 회원등록후조회() {
        MemberService service = context.getBean(MemberService.class);

        Member joinMember = new Member(1L, "주준우", Grade.BASIC);
        service.join(joinMember);
        Member foundMember = service.findMember(1L);

        Assertions.assertSame(joinMember, foundMember);
    }

    @Test
    void VIP30000원상품주문() {
        MemberService memberService = context.getBean(MemberService.class);
        OrderService orderService = context.getBean(OrderService.class);
        memberService.join(new Member(1L, "주준우", Grade.VIP));
        Order order = orderService.createOrder(1L, "짱돌", 30000);

        Assertions.assertEquals(3000, order.getDiscountPrice());
        Assertions.assertEquals(27000, order.calculatePrice());
    }
}
