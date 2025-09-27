package ru.idles.service.openai.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

/**
 * @author a.zharov
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatGptCompletionObject {
    private final List<ChatGptChoice> choices;
}
