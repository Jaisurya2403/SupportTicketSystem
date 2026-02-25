	<%@ page language="java" contentType="text/html; charset=UTF-8"
	    pageEncoding="UTF-8" %>
	<!DOCTYPE html>
	<html>
	<head>
	<meta charset="UTF-8">
	<title>Support Ticket System</title>
	
	<style>
	    body {
	        font-family: Arial, sans-serif;
	        background-color: #f4f6f8;
	        margin: 0;
	        padding: 0;
	    }
	
	    .container {
	        width: 500px;
	        margin: 100px auto;
	        background-color: #ffffff;
	        padding: 30px;
	        text-align: center;
	        border-radius: 8px;
	        box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
	    }
	
	    h1 {
	        margin-bottom: 30px;
	        color: #333;
	    }
	
	    a {
	        display: inline-block;
	        margin: 10px;
	        padding: 12px 20px;
	        text-decoration: none;
	        color: #ffffff;
	        background-color: #007bff;
	        border-radius: 5px;
	        font-size: 16px;
	        transition: background-color 0.3s ease;
	    }
	
	    a:hover {
	        background-color: #0056b3;
	    }
	
	    .footer {
	        margin-top: 25px;
	        font-size: 14px;
	        color: #777;
	    }
	</style>
	
	</head>
	<body>
	
	<div class="container">
	    <h1>Support Ticket System</h1>
	
	    <a href="add_ticket.jsp">Add Ticket</a>
	    <a href="ViewTicketServlet">View Tickets</a>
	
	    <div class="footer">
	        &copy; 2026 Support Ticket System
	    </div>
	</div>
	
	</body>
	</html>