package com.support.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.support.dao.*;
import com.support.model.Ticket;

@WebServlet("/DeleteTicketServlet")
public class DeleteTicketServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        TicketDAO dao = new TicketDAOImpl();
        dao.deleteTicket(id);
        res.sendRedirect("ViewTicketServlet");
    }
}