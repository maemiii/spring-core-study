package scan.lab;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.BeanDefinitionStoreException;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import scan.lab.alpha.AlphaWorker;
import scan.lab.beta.BetaWorker;
import scan.lab.config.AlphaScanConfig;
import scan.lab.config.BothScanConfig;

public class ComponentScanCollisionTest {
    AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AlphaScanConfig.class);

    @AfterEach
    void close() {
        context.close();
    }

    @Test
    void 제한된스캔범위_AlphaContext검증() {
        AlphaWorker worker = context.getBean(AlphaWorker.class);
        Assertions.assertNotNull(worker);
    }

    @Test
    void 제한된스캔범위_BetaContext검증() {
        Assertions.assertThrows(
                NoSuchBeanDefinitionException.class,
                () -> context.getBean(BetaWorker.class)
        );
    }

    @Test
    void 빈이름충돌예외검증() {
        Assertions.assertThrows(
                BeanDefinitionStoreException.class,
                () -> new AnnotationConfigApplicationContext(
                        BothScanConfig.class
                )
        );
    }
}
