package scan.lab.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {
        "scan.lab.alpha",
        "scan.lab.beta"
})
public class BothScanConfig {
}
