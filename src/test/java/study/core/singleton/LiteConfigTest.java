package study.core.singleton;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.core.LiteConfig;
import study.core.member.MemberRepository;

public class LiteConfigTest {
    @Test
    void LiteConfig비교() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(LiteConfig.class);

        LiteConfig config = context.getBean(LiteConfig.class);

        MemberRepository repo1 = config.memberRepository();

        MemberRepository repo2 =
                context.getBean(MemberRepository.class);

        MemberRepository repo3 =
                context.getBean(MemberRepository.class);


        Assertions.assertNotSame(repo1, repo2);
        Assertions.assertSame(repo2, repo3);

        context.close();
    }


}
