package lifecycle.annotation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ExternalConfig {
    @Bean(
            initMethod = "connect",
            destroyMethod = "disconnect"
    )
    public ExternalServer externalServer() {
        return new ExternalServer();
    }
}
