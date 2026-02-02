package elisaraeli.U5W1D1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigClass {
    
    @Bean
    public int getNumber() {
        return 42;
    }
}
