package com.telegram.bot.bot;


//import com.telegram.bot.service.Assistant;
import com.telegram.bot.service.ChatService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Slf4j
public class TelegramBot extends TelegramLongPollingBot {
    private final String botName;

    @Autowired
    ChatService chatService;

    @Qualifier("ollamaChatModel")
    @Autowired
    ChatModel chatModel;
//
//    @Autowired
//    Assistant assistant;

    public TelegramBot(String botName, String botToken){
        super(botToken);
        this.botName = botName;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if(update.hasMessage() && update.getMessage().hasText()){
            Message message = update.getMessage();
            var chatId = message.getChatId();
            log.info("MessageHHH : {}",message);
            String messageText = message.getText();
            var response = chatService.getResponse(chatId, messageText);
//            var ollamaResponse = assistant.chat(Math.toIntExact(chatId),messageText);
            log.info(messageText);
            try {
                execute(new SendMessage(chatId.toString(), response));
            } catch (TelegramApiException e) {
                log.error("Exception during processing telegram API: {}", e.getMessage());
            }
        }
    }

    @Override
    public String getBotUsername() {
        return this.botName;
    }
}
