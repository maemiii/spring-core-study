package lifecycle.lab;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.BeanCreationException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ServerConnectionTest {
    ServerConnection connection;
    AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ServerConfig.class);

    @AfterEach
    void tearDown() {
        context.close();
    }

    @BeforeEach
    void setUp() {
        connection = context.getBean(ServerConnection.class);
    }

    @Test
    void 빈초기화후_상태() {
        Assertions.assertTrue(connection.isConnected());
        Assertions.assertFalse(connection.isDestroyed());
    }

    @Test
    void 설정된_URL() {
        Assertions.assertEquals("https://study-server.com", connection.getUrl());
    }

    @Test
    void 메시지_전송() {
        Assertions.assertEquals("전송 성공: Hello Spring", connection.send("Hello Spring"));
    }

    @Test
    void 컨테이너_종료후_상태() {
        context.close();
        Assertions.assertFalse(connection.isConnected());
        Assertions.assertTrue(connection.isDestroyed());

        Assertions.assertThrows(
                IllegalStateException.class,
                () -> connection.send("테스트")
        );
    }

    @Test
    void 초기화_실패_검증() {

        Assertions.assertThrows(
                BeanCreationException.class,
                () -> new AnnotationConfigApplicationContext(InvalidServerConfig.class)
        );

    }
}
