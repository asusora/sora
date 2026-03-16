package com.sora.ai.aiservice;

import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

@AiService(
    wiringMode = AiServiceWiringMode.EXPLICIT, // 手动装配service
    chatModel = "openAiChatModel",
    streamingChatModel = "openAiStreamingChatModel"
)
public interface ConsultantService {

    /**
     * 聊天-阻塞式
     *
     * @param message
     * @return
     */
    String chat(String message);

    /**
     * 聊天-流式
     *
     * @param message
     * @return
     */
    Flux<String> chatStream(String message);
}
