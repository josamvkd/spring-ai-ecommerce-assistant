package org.josamtechie.service;

import com.openai.services.blocking.ChatService;
import lombok.RequiredArgsConstructor;
import org.josamtechie.tools.ITSupportTicketTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AIChatService
{

    private final ChatClient chatClient;
    private final ITSupportTicketTool itSupportTicketTool;

    public String chatWithAI(String message)
    {
        return chatClient
                .prompt(message)
                .system("""
                        You are an IT support assistant.
                        Help users create, update and manage support tickets.
                        Extract details like email, issue and ticket id from user input.
                        """)
                .tools(itSupportTicketTool)
                .call()
                .content();
    }
}
