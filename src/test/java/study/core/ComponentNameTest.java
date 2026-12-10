package study.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.core.discount.DiscountPolicy;
import study.core.member.MemberRepository;
import study.core.member.MemberService;
import study.core.order.OrderService;

public class ComponentNameTest {
    AnnotationConfigApplicationContext context =
            new AnnotationConfigApplicationContext(AutoAppConfig.class);

    @AfterEach
    void close() {
        context.close();
    }

    @Test
    void memberServiceImpl이름으로조회() {
        MemberService serviceByName = context.getBean("memberServiceImpl", MemberService.class);

        Assertions.assertNotNull(serviceByName);
    }

    @Test
    void memoryMemberRepository이름으로조회() {
        MemberRepository repositoryByName = context.getBean("memoryMemberRepository", MemberRepository.class);

        Assertions.assertNotNull(repositoryByName);
    }

    @Test
    void rateDiscountPolicy이름으로조회() {
        DiscountPolicy policyByName = context.getBean("rateDiscountPolicy", DiscountPolicy.class);

        Assertions.assertNotNull(policyByName);
    }

    @Test
    void orderServiceImpl이름으로조회() {
        OrderService serviceByName = context.getBean("orderServiceImpl", OrderService.class);

        Assertions.assertNotNull(serviceByName);
    }

    @Test
    void 이름조회와타입조회비교() {
        OrderService serviceByName = context.getBean("orderServiceImpl", OrderService.class);
        OrderService serviceByType = context.getBean(OrderService.class);

        Assertions.assertSame(serviceByName, serviceByType);
    }

    @Test
    void 비존재빈조회() {

        Assertions.assertThrows(
                NoSuchBeanDefinitionException.class,
                () -> context.getBean("unknownService", OrderService.class)
        );
    }


}
