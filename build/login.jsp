<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion</title>
</head>
<body>
    <h1>Connexion</h1>
    <h1>ETU : 4252</h1>
    
    <% if (request.getParameter("erreur") != null) { %>
        <p>Login ou mot de passe incorrect !</p>
    <% } %>
    
    <form method="POST" action="login">
        <p>Login : <input type="text" name="login" required></p>
        <p>Mot de passe : <input type="password" name="motpasse" required></p>
        <input type="submit" value="Se connecter">
    </form>
</body>
</html>
