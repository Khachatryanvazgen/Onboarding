package ameriabank.bot.OnboardingBot.providers;

import ameriabank.bot.OnboardingBot.pojo.TelegramCommandsProperties;
import ameriabank.bot.OnboardingBot.service.TelegramBot;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.commands.BotCommand;

import java.util.ArrayList;
import java.util.List;


@Slf4j
@Component
@RequiredArgsConstructor
public class BotCommandProvider {

    private final TelegramCommandsProperties properties;

    public List<BotCommand> getCommands(){
        List<BotCommand> commandList= new ArrayList<>();

        if(properties.getCommands() != null || !properties.getCommands().isEmpty() ){

            for(TelegramCommandsProperties.BotCommandConfig command : properties.getCommands()){
                if (command.getCommand() == null || command.getDescription() == null){
                    log.error("❌ Invalid command config: {}", command);
                    continue;
                }
                commandList.add(new BotCommand(command.getCommand(), command.getDescription()));
            }
        }
        log.info("✅ Loaded {} bot commands: {}", commandList.size(), commandList);
        return commandList;
    }

}
