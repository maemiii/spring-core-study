package injection.lab;

import injection.lab.policy.RatePolicy;
import injection.lab.service.EventDiscountService;
import injection.lab.service.GeneralDiscountService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.core.discount.DiscountPolicy;
import study.core.member.Grade;
import study.core.member.Member;

public class InjectionTest {
    AnnotationConfigApplicationContext context =
            new AnnotationConfigApplicationContext(InjectionConfig.class);

    @AfterEach
    void clear() {
        context.close();
    }

    @Test
    void VIP_20000원_일반할인() {
        GeneralDiscountService service = context.getBean(GeneralDiscountService.class);
        Member member = new Member(1L, "주준우", Grade.VIP);
        int discount = service.calculateDiscount(member, 20000);

        Assertions.assertEquals(2000, discount);
    }

    @Test
    void VIP_20000원_이벤트할인() {
        EventDiscountService service = context.getBean(EventDiscountService.class);
        Member member = new Member(1L, "주준우", Grade.VIP);
        int discount = service.calculateDiscount(member, 20000);

        Assertions.assertEquals(1000, discount);
    }

    @Test
    void VIP_5000원_일반할인() {
        GeneralDiscountService service = context.getBean(GeneralDiscountService.class);
        Member member = new Member(1L, "주준우", Grade.VIP);
        int discount = service.calculateDiscount(member, 5000);

        Assertions.assertEquals(500, discount);
    }

    @Test
    void VIP_5000원_이벤트할인() {
        EventDiscountService service = context.getBean(EventDiscountService.class);
        Member member = new Member(1L, "주준우", Grade.VIP);
        int discount = service.calculateDiscount(member, 5000);

        Assertions.assertEquals(1000, discount);
    }

    @Test
    void BASIC_20000원_일반할인() {
        GeneralDiscountService service = context.getBean(GeneralDiscountService.class);
        Member member = new Member(1L, "주준우", Grade.BASIC);
        int discount = service.calculateDiscount(member, 20000);

        Assertions.assertEquals(0, discount);
    }

    @Test
    void BASIC_20000원_이벤트할인() {
        EventDiscountService service = context.getBean(EventDiscountService.class);
        Member member = new Member(1L, "주준우", Grade.BASIC);
        int discount = service.calculateDiscount(member, 20000);

        Assertions.assertEquals(0, discount);
    }

    @Test
    void VIP_500원_일반할인() {
        GeneralDiscountService service = context.getBean(GeneralDiscountService.class);
        Member member = new Member(1L, "주준우", Grade.VIP);
        int discount = service.calculateDiscount(member, 500);

        Assertions.assertEquals(50, discount);
    }

    @Test
    void VIP_500원_이벤트할인() {
        EventDiscountService service = context.getBean(EventDiscountService.class);
        Member member = new Member(1L, "주준우", Grade.VIP);
        int discount = service.calculateDiscount(member, 500);

        Assertions.assertEquals(500, discount);
    }

    @Test
    void Primary_검증() {
        DiscountPolicy policy = context.getBean(DiscountPolicy.class);
        Member member = new Member(1L, "주준우", Grade.VIP);
        int discount = policy.discount(member, 20000);

        Assertions.assertInstanceOf(RatePolicy.class, policy);
        Assertions.assertEquals(2000, discount);
    }
}
