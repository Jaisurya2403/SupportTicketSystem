<%@ page import="java.util.*, com.support.model.Ticket" %>

<table border="1">
<tr>
<th>ID</th><th>User</th><th>Issue</th><th>Priority</th><th>Status</th><th>Action</th>
</tr>

<%
List<Ticket> list = (List<Ticket>) request.getAttribute("tickets");

if(list != null && !list.isEmpty()) {
    for(Ticket t : list) {
%>
<tr>
<td><%=t.getTicketId()%></td>
<td><%=t.getUserName()%></td>
<td><%=t.getIssueDescription()%></td>
<td><%=t.getPriority()%></td>
<td><%=t.getStatus()%></td>
<td>
<a href="DeleteTicketServlet?id=<%=t.getTicketId()%>">Delete</a>
</td>
</tr>
<%
    }
} else {
%>
<tr>
<td colspan="6">No Tickets Available</td>
</tr>
<%
}
%>

</table>