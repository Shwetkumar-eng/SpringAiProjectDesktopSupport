package com.example.ollama.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ollama.entity.Ticket;
import com.example.ollama.repository.TicketRepository;

import jakarta.transaction.Transactional;

@Service
public class TicketService {

	@Autowired
	TicketRepository repo;
	
	//create ticket
	
	@Transactional
	public Ticket createTicket(Ticket ticket) {
		
	return repo.save(ticket);	
	}
	
	//get ticket Logic 
	
	public Ticket getTicket(Long ticketId) {
		return repo.findById(ticketId).orElse(null);
	}
	
	// get ticket by username

	public Ticket getTicketByEmail(String email) {
	  return repo.findByEmail(email).orElse(null);
	}
	
	// update Ticket
	
	public Ticket updateTicket(Ticket ticket) {
		return repo.save(ticket);
		
	}
	
}
