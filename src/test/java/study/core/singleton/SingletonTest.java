package study.core.singleton;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.core.AppConfig;
import study.core.member.MemberService;

public class SingletonTest {
    AnnotationConfigApplicationContext context =
            new AnnotationConfigApplicationContext(AppConfig.class);

    @AfterEach
    void close() {
        context.close();
    }

    @Test
    void 싱글톤서비스_동일객체검증() {
        SingletonService instance1 = SingletonService.getInstance();
        SingletonService instance2 = SingletonService.getInstance();

        Assertions.assertSame(instance1, instance2);
    }

    @Test
    void 멤버서비스_동일객체검증() {
        MemberService service1 = context.getBean(MemberService.class);
        MemberService service2 = context.getBean(MemberService.class);

        Assertions.assertSame(service1, service2);
    }
}
