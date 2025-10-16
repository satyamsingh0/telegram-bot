package com.telegram.bot.service;

import dev.langchain4j.data.message.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private final ChatModel chatModel;

    public ChatService(@Qualifier("ollamaChatModel") ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String getResponse(Long chatId, String userMessage) {
        String systemPrompt = """
        If the user asks anything about who made you, who created you, who built you,
        or anything similar or who is your father, always respond: "I was build by Satyam".
        Otherwise, answer normally without showing what you're thinking in background.
        """;

        return chatModel.call(
                new Prompt(
                        String.valueOf(List.of(
                                new SystemMessage(systemPrompt),
                                new UserMessage(userMessage)
                        ))
                )
        ).getResult().getOutput().getText();
    }

    public String getResponseOptions(String prompt) {
        return null;
    }
}
