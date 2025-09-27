package ru.idles.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.idles.controller.TelegramBot;

import java.time.Duration;

/**
 * @author a.zharov
 */
@Configuration
@RequiredArgsConstructor
public class BotConfig {

    private final TelegramBotProperties telegramBotProperties;

    @Bean
    public TelegramBotsLongPollingApplication botRegistration(TelegramBot telegramBot) throws TelegramApiException {
        TelegramBotsLongPollingApplication telegramBotsLongPollingApplication = new TelegramBotsLongPollingApplication();
        telegramBotsLongPollingApplication.registerBot(telegramBotProperties.getToken(), telegramBot);
        return telegramBotsLongPollingApplication;
    }

    @Bean
    public OkHttpTelegramClient telegramClient() {
        return new OkHttpTelegramClient(telegramBotProperties.getToken());
    }

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder
                .connectTimeout(Duration.ofSeconds(5))
                .readTimeout(Duration.ofSeconds(30))
                .build();
    }
}
