package ma.enset.chatbot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class ChatMemoryConfig {

    @Bean
    public Clock applicationClock() {
        return Clock.systemUTC();
    }
}