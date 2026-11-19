package study.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.beans.factory.NoUniqueBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.core.discount.DiscountPolicy;
import study.core.discount.FixDiscountPolicy;
import study.core.member.Member;
import study.core.member.MemberService;

public class ApplicationContextTest {
    ApplicationContext appContext = new AnnotationConfigApplicationContext(AppConfig.class);
    ApplicationContext duplicateDiscountContext = new AnnotationConfigApplicationContext(DuplicateDiscountConfig.class);

    @Test
    void 정상빈조회() {
        MemberService service = appContext.getBean(MemberService.class);
        Assertions.assertNotNull(service);
    }

    @Test
    void 빈이없는경우() {
        Assertions.assertThrows(
                NoSuchBeanDefinitionException.class,
                () -> appContext.getBean(Member.class)
        );
    }

    @Test
    void 동일타입빈2개() {
        Assertions.assertThrows(
                NoUniqueBeanDefinitionException.class,
                () -> duplicateDiscountContext.getBean(DiscountPolicy.class)
        );
    }

    @Test
    void 이름으로구분() {
        DiscountPolicy bean = duplicateDiscountContext.getBean("fixDiscountPolicy", DiscountPolicy.class);
        Assertions.assertInstanceOf(FixDiscountPolicy.class, bean);
    }
}
