package ru.idles.service.openai.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * @author a.zharov
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChatGptRequest {

    private String model;
    private List<Message> messages;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Message {
        private String role;
        private String content;
    }
}
