package com.sora.ai.config;

import com.sora.ai.aiservice.ConsultantService;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @author asusora
 * @since 2026-03-16
 */
@Configuration
@RequiredArgsConstructor
public class CommonConfig {

    private final OpenAiChatModel openAiChatModel;

    // @Bean
    // public ConsultantService consultantService() {
    //     ConsultantService consultantService = AiServices.builder(ConsultantService.class)
    //         .chatModel(openAiChatModel)
    //         .build();
    //     return consultantService;
    // }
}
