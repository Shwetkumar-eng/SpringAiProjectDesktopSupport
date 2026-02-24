package com.example.ollama.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.ollama.entity.Ticket;
import com.example.ollama.service.TicketService;

@Component
public class TicketDatabaseTool {

	@Autowired
	private TicketService ticketService;
	
	@Tool(description="this tool helps to create new ticket in database")
	public Ticket createTicketTool(@ToolParam(description="Ticket fields required to create new ticket") Ticket ticket) { 
		return ticketService.createTicket(ticket);
	}
	
	@Tool(description="this tool helps to get ticket by username")
	public Ticket getTicketByUserName(@ToolParam(description="email id whose ticket is required") String email) {
		
	return ticketService.getTicketByEmail(email);	
	}
	
	@Tool(description="This tool helps to update ticket")
	public Ticket updateTicket(@ToolParam(description="new ticket detail with ticket id") Ticket ticket) {
		
		return ticketService.updateTicket(ticket);
	}
	
	// get current system tool time
	
	
	
	
	
	
	
	
	
}
