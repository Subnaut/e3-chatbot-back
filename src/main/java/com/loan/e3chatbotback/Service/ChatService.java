package com.loan.e3chatbotback.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final Client client;

    public ChatService(Client client) {
        this.client = client;
    }

    public String askGemini(String prompt) {
        try {
            System.out.println(client.apiKey());
            GenerateContentResponse response = client.models.generateContent(
                    "gemini-3.1-flash-lite-preview", prompt, null);
            return response.text();
        } catch (Exception e) {
            return "Erreur : " + e.getMessage();
        }
    }
}