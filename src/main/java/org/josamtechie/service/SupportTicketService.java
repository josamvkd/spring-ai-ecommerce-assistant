package org.josamtechie.service;

import lombok.RequiredArgsConstructor;
import org.josamtechie.model.SupportTicket;
import org.josamtechie.model.TicketPriority;
import org.josamtechie.repository.SupportTicketRepository;
import org.josamtechie.utils.TicketHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SupportTicketService
{
    private final SupportTicketRepository repository;

    public SupportTicket createSupportTicket(String desc, String email)
    {
        SupportTicket ticket = new SupportTicket();
        ticket.setTitle(TicketHelper.generateTitle(desc));
        ticket.setDescription(desc);
        ticket.setCustomerEmail(email);
        ticket.setStatus(TicketHelper.detectStatus(desc));
        ticket.setPriority(TicketHelper.detectPriority(desc));
        ticket.setCategory(TicketHelper.detectCategory(desc));
        ticket.setAssignedTo(TicketHelper.assignedEngineer(ticket.getCategory()));
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());
        ticket.setSlaDeadLine(TicketHelper.calculateSLA(ticket.getPriority()));
        return repository.save(ticket);
    }

    public SupportTicket getTicketDetails(Long id)
    {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id : " + id));
    }

    public String escalateTicket(Long id)
    {
        SupportTicket ticketDetails = getTicketDetails(id);
        ticketDetails.setIsEscalated(true);
        ticketDetails.setPriority(TicketPriority.HIGH);
        ticketDetails.setUpdatedAt(LocalDateTime.now());
        repository.save(ticketDetails);
        return "Ticket " + id + " escalated to High priority";
    }

    public String addComment(Long id, String comment)
    {
        SupportTicket ticketDetails = getTicketDetails(id);
        ticketDetails.getComments().add(comment);
        ticketDetails.setUpdatedAt(LocalDateTime.now());
        repository.save(ticketDetails);
        return "Comment added to the ticket : " + id;
    }

    public List<SupportTicket> getAllSupportTickets()
    {
        return repository.findAll();
    }
}
