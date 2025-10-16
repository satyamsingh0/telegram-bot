package com.telegram.bot.config;


//import com.telegram.bot.service.Assistant;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
//import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import org.apache.http.impl.cookie.BasicMaxAgeHandler;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {

//    @Bean
//    public ChatLanguageModel chatLanguageModel() {
//        return (ChatLanguageModel) OllamaChatModel.builder()
//                .modelName("llama3.2:3b")
//                .build();
//    }

//    OllamaApi api = OllamaApi.builder()
//            .baseUrl("http://localhost:8080")
//            .build();
//
////    @Bean
////    public Assistant assistant() {
////        return AiServices.builder(Assistant.class)
////                .chatModel(chatLanguageModel())
////                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(10))
////                .build();
////    }
//
//    @Bean
//    public ChatModel chatLanguageModel() {
//        return (ChatModel) OllamaChatModel.builder()
//                .ollamaApi(api).build();
//    }

}
