package study.core.singleton;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class StatefulServiceTest {
    ApplicationContext context = new AnnotationConfigApplicationContext(StatefulConfig.class);


    @Test
    void StatefulService_검증() {
        StatefulService service1 = context.getBean(StatefulService.class);
        StatefulService service2 = context.getBean(StatefulService.class);

        Assertions.assertSame(service1, service2);

        service1.order("A", 10000);
        Assertions.assertEquals(10000, service1.getPrice());

        service2.order("B", 20000);
        Assertions.assertEquals(20000, service2.getPrice());


        Assertions.assertEquals(20000, service1.getPrice());
    }


}
