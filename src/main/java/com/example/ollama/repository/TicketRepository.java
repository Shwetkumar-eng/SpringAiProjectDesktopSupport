package com.example.ollama.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ollama.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
Optional<Ticket> findByEmail(String email);
}
