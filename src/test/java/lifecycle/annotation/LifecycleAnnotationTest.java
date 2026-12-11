package lifecycle.annotation;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class LifecycleAnnotationTest {
    AnnotationConfigApplicationContext context;

    @AfterEach
    void tearDown() {
        context.close();
    }

    @Test
    void AnnotationServer_테스트() {
        context = new AnnotationConfigApplicationContext(AnnotationConfig.class);
        AnnotationServer server = context.getBean(AnnotationServer.class);

        Assertions.assertTrue(server.isConnected());
        Assertions.assertFalse(server.isDestroyed());

        Assertions.assertEquals("https://annotation-server.com", server.getUrl());

        Assertions.assertEquals("전송 성공: Hello", server.send("Hello"));

        context.close();

        Assertions.assertFalse(server.isConnected());
        Assertions.assertTrue(server.isDestroyed());

        Assertions.assertThrows(
                IllegalStateException.class,
                () -> server.send("Hi")
        );

    }

    @Test
    void ExternalServer_테스트() {
        context = new AnnotationConfigApplicationContext(ExternalConfig.class);
        ExternalServer server = context.getBean(ExternalServer.class);

        Assertions.assertTrue(server.isConnected());
        Assertions.assertFalse(server.isDestroyed());

        context.close();

        Assertions.assertFalse(server.isConnected());
        Assertions.assertTrue(server.isDestroyed());
    }

    @Test
    void 직접_new로_생성() {
        AnnotationServer server = new AnnotationServer();
        context = new AnnotationConfigApplicationContext(AnnotationConfig.class);

        server.setUrl("https://manual-server.com");

        System.out.println("server.isConnected() = " + server.isConnected());

        server.initialize();

        System.out.println("server.isConnected() = " + server.isConnected());

        context.close();

        Assertions.assertFalse(server.isDestroyed());
    }
}
