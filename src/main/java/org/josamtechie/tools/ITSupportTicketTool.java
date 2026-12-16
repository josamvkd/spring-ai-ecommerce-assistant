package org.josamtechie.tools;

import lombok.RequiredArgsConstructor;
import org.josamtechie.model.SupportTicket;
import org.josamtechie.service.SupportTicketService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ITSupportTicketTool
{
    private final SupportTicketService service;

    @Tool(description = "Create a support ticket when the user reports an issue needing follow-up or asks to raise one.")
    public SupportTicket createSupportTicket(
            @ToolParam(description = "Summary of the issue, based only on what the user said") String desc,
            @ToolParam(description = "User's email address; ask if missing, never guess") String email) {

        return service.createSupportTicket(desc, email);
    }

    @Tool(description = "Get the details of an existing support ticket by its ID.")
    public SupportTicket getTicketDetails(
            @ToolParam(description = "Ticket ID provided by the user; ask if missing, never guess") Long id) {

        return service.getTicketDetails(id);
    }

    @Tool(description = "Escalate an existing support ticket when the user asks for escalation or the issue is urgent or unresolved.")
    public String escalateTicket(
            @ToolParam(description = "ID of the ticket to escalate; ask if missing, never guess") Long id) {

        return service.escalateTicket(id);
    }

    @Tool(description = "Add a comment to an existing support ticket when the user wants to share an update or extra details.")
    public String addComment(
            @ToolParam(description = "ID of the ticket to comment on; ask if missing, never guess") Long id,
            @ToolParam(description = "Comment text, based only on what the user said") String comment) {

        return service.addComment(id, comment);
    }

    @Tool(description = "Get all support tickets. Use only when the user asks to list or view all tickets, not for a single ticket ID.")
    public List<SupportTicket> getAllSupportTickets() {
        return service.getAllSupportTickets();
    }


}
