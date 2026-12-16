package org.josamtechie.repository;

import org.josamtechie.model.SupportTicket;
import org.josamtechie.model.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SupportTicketRepository extends JpaRepository<SupportTicket, Long>
{
    List<SupportTicket> findByStatus(TicketStatus status);
    List<SupportTicket> findByAssignedTo(String assignedTo);
}
