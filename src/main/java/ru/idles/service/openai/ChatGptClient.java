package ru.idles.service.openai;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.idles.config.ChatGptProperties;
import ru.idles.service.openai.entity.ChatGptCompletionObject;
import ru.idles.service.openai.entity.ChatGptRequest;

import java.util.List;

/**
 * @author a.zharov
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ChatGptClient {

    private final ChatGptProperties chatGptProperties;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public ChatGptCompletionObject createChatCompletion(String msg) {

        String body;
        try {
            ChatGptRequest request = new ChatGptRequest(
                    "gpt-5",
                    List.of(
                            new ChatGptRequest.Message("user", msg)
                    )
            );
            body = objectMapper.writeValueAsString(request);
        }
        catch (JsonProcessingException e) {
            log.error("Ошибка сериализации JSON", e);
            return null;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " + chatGptProperties.getToken());
        headers.add(HttpHeaders.CONTENT_TYPE, "application/json");

        HttpEntity<String> requestEntity = new HttpEntity<>(body, headers);
        ResponseEntity<ChatGptCompletionObject> responseEntity = restTemplate.postForEntity(
                chatGptProperties.getCompletionsAddress(),
                requestEntity,
                ChatGptCompletionObject.class);

        return responseEntity.getBody();

    }
}
