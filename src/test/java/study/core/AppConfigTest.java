package study.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import study.core.member.Grade;
import study.core.member.Member;
import study.core.member.MemberService;
import study.core.order.Order;
import study.core.order.OrderService;

public class AppConfigTest {
    AppConfig config = new AppConfig();

    MemberService memberService = config.memberService();
    OrderService orderService = config.orderService();

    @Test
    void VIP등록후주문() {

        memberService.join(new Member(1L, "name", Grade.VIP));

        Order order = orderService.createOrder(1L, "물건", 20000);

        Assertions.assertEquals(18000, order.calculatePrice());
    }

    @Test
    void BASIC등록후주문() {
        memberService.join(new Member(2L, "name2", Grade.BASIC));

        Order order = orderService.createOrder(2L, "물건", 20000);

        Assertions.assertEquals(20000, order.calculatePrice());
    }

    @Test
    void 주문서비스조회() {
        memberService.join(new Member(3L, "name3", Grade.BASIC));
        Order order = orderService.createOrder(3L, "물건", 30000);

        Assertions.assertEquals(3L, order.getMemberId());
        Assertions.assertEquals(30000, order.calculatePrice());
    }

}
