package ameriabank.bot.OnboardingBot.service;

import ameriabank.bot.OnboardingBot.config.BotConfig;
import ameriabank.bot.OnboardingBot.providers.BotCommandProvider;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.commands.SetMyCommands;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.commands.BotCommand;
import org.telegram.telegrambots.meta.api.objects.commands.scope.BotCommandScopeDefault;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.List;

@Slf4j
@Component
public class TelegramBot extends TelegramLongPollingBot {
    final BotConfig botConfig;
    @Autowired
    private BotCommandProvider botCommandProvider;

    @PostConstruct
    public void init() {
        registerBotCommands();
    }

    public TelegramBot(BotConfig botConfig) {
        this.botConfig = botConfig;
    }


    @Override
    public String getBotUsername() {
        return botConfig.getBotName();
    }

    @Override
    public String getBotToken() {
        return botConfig.getBotToken();
    }

    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage() && update.getMessage().hasText()) {
            String message = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            switch (message) {
                case "/start":
                    startCommandReceived(chatId,update.getMessage().getChat().getFirstName());
                    break;

            }
        }
    }

    private void registerBotCommands() {
        List<BotCommand> commands = botCommandProvider.getCommands();
        try {
            this.execute(new SetMyCommands(commands, new BotCommandScopeDefault(), null));
            log.info("✅ Bot commands registered successfully: {}", commands);
        } catch (TelegramApiException e) {
            log.error("❌ Error setting bot's command list: {}", e.getMessage(), e);
        }
    }

    private void startCommandReceived(Long chatId,String firstName) {

        String answer = "Hi \uD83D\uDC4B,  " + firstName + " nice to meet you!";
        log.info("Starting command received for " + chatId + ": " + answer);
        try {
            sendMessage(chatId,answer);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }


    private void sendMessage(Long chatId,String textToSend) throws TelegramApiException {
        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(textToSend);
            execute(message);
    }

}
