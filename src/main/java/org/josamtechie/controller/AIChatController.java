package org.josamtechie.controller;

import lombok.RequiredArgsConstructor;
import org.josamtechie.service.AIChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AIChatController
{
    private final AIChatService service;

    @GetMapping("/chat")
    public String chatWithAI(@RequestParam String message)
    {
        return service.chatWithAI(message);
    }
}
