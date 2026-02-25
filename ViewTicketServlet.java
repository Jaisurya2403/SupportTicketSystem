package com.support.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.support.dao.*;

@WebServlet("/ViewTicketServlet")
public class ViewTicketServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        TicketDAO dao = new TicketDAOImpl();
        req.setAttribute("tickets", dao.getAllTickets());

        RequestDispatcher rd =
                req.getRequestDispatcher("view_tickets.jsp");
        rd.forward(req, res);
    }
}