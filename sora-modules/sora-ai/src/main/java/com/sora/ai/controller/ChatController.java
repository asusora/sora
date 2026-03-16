package com.sora.ai.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import com.sora.ai.aiservice.ConsultantService;
import com.sora.common.core.domain.R;
import dev.langchain4j.model.openai.OpenAiChatModel;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * AI-CHAT服务
 *
 * @author asusora
 * @since 2026-03-16
 */
@SaIgnore
@RestController
@RequiredArgsConstructor
@RequestMapping("/ai/chat")
public class ChatController {

    private final ConsultantService consultantService;

    /**
     * 聊天
     *
     * @param message
     * @return
     */
    @GetMapping
    public R<String> chat(String message) {
        String chat = consultantService.chat(message);
        return R.ok(chat);
    }

    /**
     * 聊天-流式
     *
     * @param message
     * @return
     */
    @GetMapping(value = "/stream", produces = "text/event-stream;charset=UTF-8")
    public Flux<String> chatStream(String message) {
        return consultantService.chatStream(message);
    }
}
