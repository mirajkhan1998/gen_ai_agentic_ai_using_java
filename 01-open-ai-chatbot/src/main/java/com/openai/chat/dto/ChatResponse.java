package com.openai.chat.dto;

public class ChatResponse {

	private String response;

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

	public ChatResponse(String response) {
		this.response = response;
	}
}
