package ru.idles.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.idles.service.openai.ChatGptClient;
import ru.idles.service.openai.entity.ChatGptCompletionObject;

/**
 * @author a.zharov
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TelegramBotUpdateHandler {

    private final OkHttpTelegramClient telegramClient;
    private final ChatGptClient chatGptClient;

    public void handleUpdate(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            processTextMsg(update);
        }
    }

    private void processTextMsg(Update update) {
        String inputMsg = update.getMessage().getText();
        ChatGptCompletionObject chatGptAnswerObject = chatGptClient.createChatCompletion(inputMsg);

        String chatGptAnswer = chatGptAnswerObject.getChoices().getFirst().getChatGptMessage().getContent();

        SendMessage answerMsg = SendMessage.builder()
                .chatId(update.getMessage().getChatId())
                .text(chatGptAnswer)
                .build();
        String userName = update.getMessage().getFrom().getUserName();
        sendAnswerMsg(answerMsg, userName);
    }

    private void sendAnswerMsg(SendMessage answerMsg, String userName) {
        try {
            telegramClient.execute(answerMsg);
        }
        catch (TelegramApiException e) {
            log.error("Ошибка при отправке сообщения пользователю [{}] : {}", userName, e.getMessage());
        }
    }
}
