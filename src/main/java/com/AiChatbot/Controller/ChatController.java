package com.AiChatbot.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
	private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    /**
     * Simple GET endpoint to handle user messages and get a response from the AI.
     * Example usage: GET http://localhost:8080/chat?message=What is Java?
     */
    @GetMapping("/chat")
    public String chat(@RequestParam(value = "message", defaultValue = "Tell me a joke") String message) {

        // --- CORE AI CALL ---
        String aiResponse = chatClient.prompt()
            .user(message) // Pass the user's message as the prompt
            .call()        // Execute the call to the configured LLM
            .content();    // Extract the text content of the response

        return aiResponse;
    }

    // --- NEXT STEP: OPTIONAL INTEGRATION OF PHASE 3 ---
    // In a more complex scenario, you would first call your OpenNLPProcessor 
    // to extract entities, and then modify the 'message' prompt 
    // based on those entities before calling chatClient.

    // Example:
    // String entity = OpenNLPProcessor.findLocation(message);
    // String enhancedPrompt = "The user is planning a trip to " + entity + ". " + message;
    // ... then use enhancedPrompt in the chatClient.prompt() call.
}

