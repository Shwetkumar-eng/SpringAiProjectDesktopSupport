package com.example.ollama.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class EmailTool {

	@Tool(description="this tool helps to send email to support team new ticket")
	public void sendEmailToSupportTeam(@ToolParam(description="Email id associated with ticket for contact information") String email, @ToolParam(description="Short description of ticket summary")  String message) {
		
		
	}
	
}
