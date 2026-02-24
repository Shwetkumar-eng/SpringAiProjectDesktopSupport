package com.example.ollama.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ollama.service.AiService;

@RestController
public class AiController {

	@Autowired
	AiService aiService;
	
	@GetMapping("/ai")
	public ResponseEntity<String> getResponse(@RequestParam String query){
		
	return ResponseEntity.ok(aiService.getResponseFromAssistant(query));	
	}
}
