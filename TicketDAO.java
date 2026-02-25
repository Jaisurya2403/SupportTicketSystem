package com.support.dao;

import java.util.List;
import com.support.model.Ticket;

public interface TicketDAO {
    void addTicket(Ticket ticket);
    List<Ticket> getAllTickets();
    void deleteTicket(int ticketId);
}