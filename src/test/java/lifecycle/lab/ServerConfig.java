package lifecycle.lab;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServerConfig {
    @Bean
    public ServerConnection serverConnection() {
        ServerConnection connection = new ServerConnection();
        connection.setUrl("https://study-server.com");
        return connection;
    }
}
