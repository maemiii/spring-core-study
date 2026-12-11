package lifecycle.annotation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AnnotationConfig {
    @Bean
    public AnnotationServer annotationServer() {
        AnnotationServer server = new AnnotationServer();
        server.setUrl("https://annotation-server.com");
        return server;
    }
}
