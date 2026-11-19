package study.core.singleton;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StatefulConfig {

    @Bean
    public StatefulService statefulService() {
        return new StatefulService();
    }

    @Bean
    public StatelessService statelessService() {
        return new StatelessService();
    }
}
