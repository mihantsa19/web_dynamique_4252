<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.Ordinateur" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter </title>
</head>
<body>
    <%
        Ordinateur o = (Ordinateur) request.getAttribute("ordinateur");
        boolean isModification = (o != null);
        String titre = isModification ? "Modifier un ordinateur" : "Ajouter un ordinateur";
        String action = isModification ? "showform" : "ordi";
    %>
    <h1><%= titre %></h1>
    <h1>ETU : 4252</h1>
    
    <form method="POST" action="<%= action %>">
        <% if (isModification) { %>
            <input type="hidden" name="id" value="<%= o.getId() %>">
        <% } %>
        
        <p>Marque : <input type="text" name="marque" value="<%= isModification ? o.getMarque() : "" %>"></p>
        <p>Modele : <input type="text" name="modele" value="<%= isModification ? o.getModele() : "" %>"></p>
        <p>RAM : <input type="number" name="ram" value="<%= isModification ? o.getRam() : "" %>"></p>
        <p>Processeur : <input type="text" name="processeur" value="<%= isModification ? o.getProcesseur() : "" %>"></p>
        <p>Disque dur : <input type="number" name="disquedur" value="<%= isModification ? o.getDisquedur() : "" %>"></p>
        <input type="submit" value="<%= isModification ? "Modifier" : "Ajouter" %>">
    </form>
    <p><a href="ordi">Voir la liste</a></p>
</body>
</html>