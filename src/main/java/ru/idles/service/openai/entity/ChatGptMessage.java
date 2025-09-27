package ru.idles.service.openai.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/**
 * @author a.zharov
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatGptMessage {
    private final String role;
    private final String content;
}
