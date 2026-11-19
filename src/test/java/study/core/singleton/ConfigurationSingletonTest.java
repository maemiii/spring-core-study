package study.core.singleton;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.core.AppConfig;
import study.core.member.MemberRepository;

public class ConfigurationSingletonTest {
    @Test
    void 설정클래스타입확인() {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        AppConfig config = context.getBean(AppConfig.class);

        System.out.println(config.getClass().getName());

        context.close();
    }

    @Test
    void 설정메소드와빈조회비교() {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        AppConfig config = context.getBean(AppConfig.class);

        MemberRepository repo1 = config.memberRepository();
        MemberRepository repo2 = context.getBean(MemberRepository.class);

        Assertions.assertSame(repo1, repo2);

        context.close();

    }


}
