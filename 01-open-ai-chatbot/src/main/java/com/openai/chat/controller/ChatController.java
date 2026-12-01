package com.openai.chat.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.openai.chat.dto.ChatRequest;
import com.openai.chat.dto.ChatResponse;
import com.openai.chat.service.ChatService;

@RequestMapping("/api/chat")
@RestController
public class ChatController {

	@Autowired
	private ChatService chatService;

	@PostMapping
	public ChatResponse chat(@RequestBody ChatRequest chatRequest) {

		String answer = chatService.askQuestion(chatRequest.getMessage());

		return new ChatResponse(answer);
	}

}
