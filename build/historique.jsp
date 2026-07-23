<%@ page import="java.sql.*, java.util.*" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Historique des états</title>
</head>
<body>
    <h1>Historique des états des ordinateurs</h1>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>ID Ordinateur</th>
            <th>État</th>
            <th>Date</th>
            <th>Observation</th>
        </tr>
        <%
            try {
                Class.forName("org.postgresql.Driver");
                Connection conn = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/parc_info",
                    "parc_user", "parc123"
                );
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM ordinateur_etat ORDER BY id DESC");
                while (rs.next()) {
        %>
        <tr>
            <td><%= rs.getInt("id") %></td>
            <td><%= rs.getInt("id_ordinateur") %></td>
            <td><%= rs.getString("etat") %></td>
            <td><%= rs.getDate("date_etat") %></td>
            <td><%= rs.getString("observation") %></td>
        </tr>
        <%
                }
                rs.close();
                stmt.close();
                conn.close();
            } catch (Exception e) {
                out.println("<p>Erreur: " + e.getMessage() + "</p>");
            }
        %>
    </table>
    <p><a href="ordi">Retour à la liste</a></p>
</body>
</html>