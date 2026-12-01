package com.openai.chat.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
	
	@Autowired
	private  ChatClient chatClient;
	
	
	public String askQuestion(String message) {
		return chatClient.prompt().user(message).call().content();
	}

}
