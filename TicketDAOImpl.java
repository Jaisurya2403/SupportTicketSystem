package com.support.dao;

import java.sql.*;
import java.util.*;
import com.support.model.Ticket;
import com.support.util.DBConnection;

public class TicketDAOImpl implements TicketDAO {

    public void addTicket(Ticket t) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO ticket(username, issuedescription, priority, status) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, t.getUserName());
            ps.setString(2, t.getIssueDescription());
            ps.setString(3, t.getPriority());
            ps.setString(4, t.getStatus());
            ps.executeUpdate();
            int rows = ps.executeUpdate();
            System.out.println("Rows inserted: " + rows);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Ticket> getAllTickets() {
        List<Ticket> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM ticket");

            while (rs.next()) {
                Ticket t = new Ticket();
                t.setTicketId(rs.getInt("ticketid"));
                t.setUserName(rs.getString("username"));
                t.setIssueDescription(rs.getString("issuedescription"));
                t.setPriority(rs.getString("priority"));
                t.setStatus(rs.getString("status"));
                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void deleteTicket(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM ticket WHERE ticketid=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}