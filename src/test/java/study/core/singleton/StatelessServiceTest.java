package study.core.singleton;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class StatelessServiceTest {
    AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(StatefulConfig.class);

    @AfterEach
    void close() {
        context.close();
    }

    @Test
    void StatelessService_검증() {
        StatelessService service1 = context.getBean(StatelessService.class);
        StatelessService service2 = context.getBean(StatelessService.class);

        Assertions.assertSame(service1, service2);

        int result1 = service1.order("A", 10000);
        Assertions.assertEquals(10000, result1);

        int result2 = service2.order("B", 20000);
        Assertions.assertEquals(20000, result2);


        Assertions.assertEquals(10000, result1);
    }
}
