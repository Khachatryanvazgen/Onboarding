package ameriabank.bot.OnboardingBot.pojo;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "telegram")
@Data
public class TelegramCommandsProperties {

    private List<BotCommandConfig> commands;


    @Data
    public static class BotCommandConfig {
        private String command;
        private String description;
    }
}