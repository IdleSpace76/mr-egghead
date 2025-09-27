package ru.idles.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author a.zharov
 */
@Configuration
@ConfigurationProperties(prefix = "gpt")
@Getter
@Setter
public class ChatGptProperties {
    private String token;
    private String completionsAddress;
}
