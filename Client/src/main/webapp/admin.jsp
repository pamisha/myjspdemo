<%@ page import="java.sql.*" %>
<html>
<head><title>Admin - Manage Clients</title></head>
<body>
<h2>Registered Clients</h2>
<table border="1" cellpadding="8" cellspacing="0">
<tr>
  <th>ID</th><th>Full Name</th><th>Email</th><th>Gender</th><th>Phone</th><th>Action</th>
</tr>
<%
try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/clientdb", "root", "Pamisha@12//");
    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery("SELECT * FROM users ORDER BY id DESC");
    while (rs.next()) {
%>
<tr>
  <td><%= rs.getInt("id") %></td>
  <td><%= rs.getString("full_name") %></td>
  <td><%= rs.getString("email") %></td>
  <td><%= rs.getString("gender") %></td>
  <td><%= rs.getString("phone") %></td>
  <td>
    <a href="update.jsp?id=<%= rs.getInt("id") %>">Update</a> |
    <a href="DeleteServlet?id=<%= rs.getInt("id") %>">Delete</a>
  </td>
</tr>
<%
    }
    con.close();
} catch (Exception e) {
    out.println("Error: " + e.getMessage());
}
%>
</table>
<p><a href="registration.html">New Registration</a></p>
</body>
</html>
