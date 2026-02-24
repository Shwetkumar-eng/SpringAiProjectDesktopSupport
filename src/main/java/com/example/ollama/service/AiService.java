package com.example.ollama.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import com.example.ollama.tool.EmailTool;
import com.example.ollama.tool.TicketDatabaseTool;

@Service
public class AiService {

	@Value("classpath:/helpdesk-system.st")
	private Resource resource;
	
	@Autowired
	private  ChatClient chatClient;
	@Autowired
	private TicketDatabaseTool ticketDatabaseTool;
	
	@Autowired
	private EmailTool email;
	
	public String getResponseFromAssistant(String query) {
		
		return this.chatClient.prompt()
				//.advisors(advi->advi.param(ChatMemory.CONVERSATION_ID, advi))
				.tools(ticketDatabaseTool,email)
				.system(resource)
				.user(query).call().content();
	}
}
