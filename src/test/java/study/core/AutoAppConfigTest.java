package study.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.core.discount.DiscountPolicy;
import study.core.member.Grade;
import study.core.member.Member;
import study.core.member.MemberRepository;
import study.core.member.MemberService;
import study.core.order.Order;
import study.core.order.OrderService;

public class AutoAppConfigTest {
    AnnotationConfigApplicationContext context =
            new AnnotationConfigApplicationContext(AutoAppConfig.class);

    @AfterEach
    void close() {
        context.close();
    }

    @Test
    void MemberService빈조회() {
        MemberService service = context.getBean(MemberService.class);
        Assertions.assertNotNull(service);
    }

    @Test
    void MemberRepository빈조회() {
        MemberRepository repository = context.getBean(MemberRepository.class);
        Assertions.assertNotNull(repository);
    }

    @Test
    void DiscountPolicy빈조회() {
        DiscountPolicy policy = context.getBean(DiscountPolicy.class);
        Assertions.assertNotNull(policy);
    }

    @Test
    void OrderService빈조회() {
        OrderService service = context.getBean(OrderService.class);
        Assertions.assertNotNull(service);
    }

    @Test
    void 회원등록후조회() {
        MemberService service = context.getBean(MemberService.class);
        Member joinMember = new Member(1L, "김도윤", Grade.VIP);
        service.join(joinMember);

        Member foundMember = service.findMember(1L);
        Assertions.assertSame(foundMember, joinMember);
    }

    @Test
    void VIP회원2만원주문() {
        MemberService memberService = context.getBean(MemberService.class);
        OrderService orderService = context.getBean(OrderService.class);
        memberService.join(new Member(1L, "김도윤", Grade.VIP));

        Order order = orderService.createOrder(1L, "과자", 20000);
        Assertions.assertEquals(2000, order.getDiscountPrice());
    }

    @Test
    void 같은빈2번조회() {
        MemberService service1 = context.getBean(MemberService.class);
        MemberService service2 = context.getBean(MemberService.class);

        Assertions.assertSame(service1, service2);
    }


}
