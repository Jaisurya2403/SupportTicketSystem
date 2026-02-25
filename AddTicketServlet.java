package com.support.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.support.dao.*;
import com.support.model.Ticket;

@WebServlet("/AddTicketServlet")
public class AddTicketServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Ticket t = new Ticket();
        t.setUserName(req.getParameter("username"));
        t.setIssueDescription(req.getParameter("issue"));
        t.setPriority(req.getParameter("priority"));
        t.setStatus(req.getParameter("status"));

        TicketDAO dao = new TicketDAOImpl();
        dao.addTicket(t);

        res.sendRedirect("ViewTicketServlet");
    }
}