package com.example.ollama.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name="help_desk_tickets")
public class Ticket {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Lob
	private String summary;
	
	@Column(unique = true)
	private String email;
	
	@Enumerated(EnumType.STRING)
	private Priority priority;
	
	@Column(length = 1000)
	private String description;
	
	private String catagory;
	
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
	
	@Enumerated(EnumType.STRING)
	private Status status;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSummary() {
		return summary;
	}
	public void setSummary(String summary) {
		this.summary = summary;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Priority getPriority() {
		return priority;
	}
	public void setPriority(Priority priority) {
		this.priority = priority;
	}
	public LocalDateTime getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(LocalDateTime createdOn) {
		this.createdOn = createdOn;
	}
	public LocalDateTime getUpdatedOn() {
		return updatedOn;
	}
	public void setUpdatedOn(LocalDateTime updatedOn) {
		updatedOn = updatedOn;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
		
		
		
		
		
		
		
		
		
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCatagory() {
		return catagory;
	}
	public void setCatagory(String catagory) {
		this.catagory = catagory;
	}
	
	
	
	
	
	
	
	
	public Ticket() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Ticket(long id, String summary, String email, Priority priority, String description, String catagory,
			LocalDateTime createdOn, LocalDateTime updatedOn, Status status) {
		super();
		this.id = id;
		this.summary = summary;
		this.email = email;
		this.priority = priority;
		this.description = description;
		this.catagory = catagory;
		this.createdOn = createdOn;
		this.updatedOn = updatedOn;
		this.status = status;
	}
	public Ticket(String summary, String email, Priority priority, String description, String catagory,
			LocalDateTime createdOn, LocalDateTime updatedOn, Status status) {
		super();
		this.summary = summary;
		this.email = email;
		this.priority = priority;
		this.description = description;
		this.catagory = catagory;
		this.createdOn = createdOn;
		this.updatedOn = updatedOn;
		this.status = status;
	}
	@PrePersist
	void preSave() {
		if(this.createdOn==null) {
			this.createdOn=LocalDateTime.now();
		}
		this.updatedOn=LocalDateTime.now();
	}
	
	@PreUpdate
	void preUpdate() {
	this.updatedOn=LocalDateTime.now();	
	}
	
	
	
	
	
	
}
