<%@ page import="java.util.*, model.Ordinateur" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Liste des ordinateurs</title>
</head>
<body>
    <h1>Liste des ordinateurs</h1>
    <h1>ETU : 4252</h1>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Marque</th>
            <th>Modèle</th>
            <th>RAM</th>
            <th>Processeur</th>
            <th>Disque dur</th>
            <th>Action</th>   
            <th>Supprimer</th>
        </tr>
        <%
            List<Ordinateur> ordinateurs = (List<Ordinateur>) request.getAttribute("ordinateurs");
            if (ordinateurs != null) {
                for (Ordinateur o : ordinateurs) {
        %>
        <tr>
            <td><%= o.getId() %></td>
            <td><%= o.getMarque() %></td>
            <td><%= o.getModele() %></td>
            <td><%= o.getRam() %></td>
            <td><%= o.getProcesseur() %></td>
            <td><%= o.getDisquedur() %></td>
            <td>
                <a href="showform?id=<%= o.getId() %>">Modifier</a> 
            </td>
            <td>
              <a href="ordi?delete=<%= o.getId() %>" onclick="return confirm('Supprimer ?')">Supprimer</a>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>
    <p><a href="form.jsp">Ajouter un ordinateur</a></p>
    <p><a href="etat.jsp">Gérer les états</a></p>
    <p><a href="rapport"> Rapport des états</a></p>
    <p><a href="historique.jsp">historique</a></p>
</body>
</html>