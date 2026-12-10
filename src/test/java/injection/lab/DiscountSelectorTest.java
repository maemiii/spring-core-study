package injection.lab;

import injection.lab.service.DiscountSelector;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.core.member.Grade;
import study.core.member.Member;

public class DiscountSelectorTest {
    AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(InjectionConfig.class);

    @AfterEach
    void clear() {
        context.close();
    }

    @Test
    void VIP_20000원_할인_검증() {
        DiscountSelector selector = context.getBean(DiscountSelector.class);
        Member member = new Member(1L, "주준우", Grade.VIP);
        int rateDiscountAmount = selector.calculate("ratePolicy", member, 20000);
        int fixDiscountAmount = selector.calculate("fixPolicy", member, 20000);

        Assertions.assertEquals(2000, rateDiscountAmount);
        Assertions.assertEquals(1000, fixDiscountAmount);
    }

    @Test
    void BASIC_20000원_할인_검증() {
        DiscountSelector selector = context.getBean(DiscountSelector.class);
        Member member = new Member(1L, "주준우", Grade.BASIC);
        int rateDiscountAmount = selector.calculate("ratePolicy", member, 20000);
        int fixDiscountAmount = selector.calculate("fixPolicy", member, 20000);

        Assertions.assertEquals(0, rateDiscountAmount);
        Assertions.assertEquals(0, fixDiscountAmount);
    }

    @Test
    void VIP_500원_할인_검증() {
        DiscountSelector selector = context.getBean(DiscountSelector.class);
        Member member = new Member(1L, "주준우", Grade.VIP);
        int rateDiscountAmount = selector.calculate("ratePolicy", member, 500);
        int fixDiscountAmount = selector.calculate("fixPolicy", member, 500);

        Assertions.assertEquals(50, rateDiscountAmount);
        Assertions.assertEquals(500, fixDiscountAmount);
    }

    @Test
    void getPolicyCount_검증() {
        DiscountSelector selector = context.getBean(DiscountSelector.class);
        int policyCount = selector.getPolicyCount();

        Assertions.assertEquals(2, policyCount);
    }

    @Test
    void hasPolicy_검증() {
        DiscountSelector selector = context.getBean(DiscountSelector.class);

        Assertions.assertTrue(selector.hasPolicy("ratePolicy"));
        Assertions.assertTrue(selector.hasPolicy("fixPolicy"));
        Assertions.assertFalse(selector.hasPolicy("unknownPolicy"));
    }

    @Test
    void calculate_검증() {
        DiscountSelector selector = context.getBean(DiscountSelector.class);
        Member member = new Member(1L, "주준우", Grade.VIP);

        IllegalArgumentException exception = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> selector.calculate("unknownPolicy", member, 20000)
        );

        Assertions.assertTrue(
                exception.getMessage().contains("unknownPolicy")
        );

    }
}
