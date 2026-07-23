<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Rapport des états</title>
    
</head>
<body>
    <div class="container">
        <h1> Rapport des états</h1>
        <h2>ETU : 4252</h2>
        
      
        
        <div class="date-input">
            <form method="POST" action="rapport">
                <label for="date">Choisir une date :</label>
                <input type="date" id="date" name="date" value="<%= request.getAttribute("dateRapport") != null ? request.getAttribute("dateRapport") : "" %>" required>
                <button type="submit">Générer</button>
            </form>
        </div>
        
        <%
            String erreur = (String) request.getAttribute("erreur");
            if (erreur != null) {
        %>
            <p class="erreur">❌ Erreur: <%= erreur %></p>
        <%
            }
        %>
        
        <%
            Integer fonctionnel = (Integer) request.getAttribute("fonctionnel");
            Integer disfonctionnel = (Integer) request.getAttribute("disfonctionnel");
            Integer total = (Integer) request.getAttribute("total");
            String dateRapport = (String) request.getAttribute("dateRapport");
            List<Map<String, Object>> pannes = (List<Map<String, Object>>) request.getAttribute("pannes");
            
            if (fonctionnel != null && disfonctionnel != null && dateRapport != null) {
        %>
        
        <div class="resultat">
            <h3> Rapport du : <strong><%= dateRapport %></strong></h3>
            <p><strong>Total ordinateurs :</strong> <%= total %></p>
            
            <div class="stat">
                <div class="stat-item fonctionnel">
                    <div class="nombre"><%= fonctionnel %></div>
                    <div class="label">✅ Fonctionnel</div>
                </div>
                <div class="stat-item disfonctionnel">
                    <div class="nombre"><%= disfonctionnel %></div>
                    <div class="label">❌ Disfonctionnel</div>
                </div>
            </div>
            
            <%
                if (pannes != null && !pannes.isEmpty()) {
            %>
            <h3>🔧 Détail des pannes</h3>
            <table>
                <tr>
                    <th>Type de panne</th>
                    <th>Nombre</th>
                    <th>Observations</th>
                </tr>
                <%
                    for (Map<String, Object> p : pannes) {
                        String typePanne = (String) p.get("type_panne");
                        Integer totalPanne = (Integer) p.get("total");
                        String observations = (String) p.get("observations");
                %>
                <tr>
                    <td><%= typePanne %></td>
                    <td><%= totalPanne %></td>
                    <td><%= observations != null ? observations : "" %></td>
                </tr>
                <%
                    }
                %>
            </table>
            <%
                } else {
            %>
            <p style="text-align:center; color:green;">✅ Aucune panne enregistrée à cette date.</p>
            <%
                }
            %>
        </div>
        
        <%
            }
        %>
        
        <div class="lien">
            <a href="ordi">← Retour à la liste</a>
        </div>
    </div>
</body>
</html>