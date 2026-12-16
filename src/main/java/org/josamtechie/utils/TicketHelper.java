package org.josamtechie.utils;

import org.josamtechie.model.TicketCategory;
import org.josamtechie.model.TicketPriority;
import org.josamtechie.model.TicketStatus;

import java.time.LocalDateTime;

public class TicketHelper
{
    public static TicketStatus detectStatus(String text)
    {
        if (text == null) return TicketStatus.OPEN;

        text = text.toLowerCase();
        if (text.contains("closed") || text.contains("resolved") || text.contains("fixed"))
            return TicketStatus.CLOSED;
        if (text.contains("in progress") || text.contains("working on") || text.contains("investigating"))
            return TicketStatus.IN_PROGRESS;
        return TicketStatus.OPEN;
    }

    public static TicketPriority detectPriority(String text)
    {
        text = text.toLowerCase();
        if (text.contains("production") || text.contains("down")) return TicketPriority.HIGH;
        if (text.contains("slow") || text.contains("error")) return TicketPriority.MEDIUM;
        return TicketPriority.LOW;
    }

    public static TicketCategory detectCategory(String text)
    {
        text = text.toLowerCase();
        if (text.contains("bug") || text.contains("exception")) return TicketCategory.BUG;
        if (text.contains("feature")) return TicketCategory.FEATURE;
        if (text.contains("down")) return TicketCategory.INCIDENT;
        return TicketCategory.SUPPORT;
    }

    public static String assignedEngineer(TicketCategory category)
    {
        return switch (category) {
            case BUG -> "backend-team";
            case FEATURE -> "product-team";
            case INCIDENT -> "devops-team";
            default -> "support-team";
        };
    }

    public static LocalDateTime calculateSLA(TicketPriority priority)
    {
        return switch (priority) {
            case HIGH -> LocalDateTime.now().plusHours(2);
            case MEDIUM -> LocalDateTime.now().plusHours(8);
            case LOW -> LocalDateTime.now().plusDays(1);
        };
    }

    public static String generateTitle(String desc)
    {
        return desc.length() > 30 ? desc.substring(0, 30) + "..." : desc;
    }

}
