package servlet;

import model.DBConnection;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.*;

public class RapportServlet extends HttpServlet {
    
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
    
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("utilisateur") == null) {
            res.sendRedirect("login.jsp");
            return;
        }
        
     
        String dateRapport = req.getParameter("date");
        
     
        if (dateRapport == null || dateRapport.trim().isEmpty()) {
            dateRapport = java.time.LocalDate.now().toString();
        }
        
        try {
            Connection conn = DBConnection.getConnection();
            
            String sqlFonctionnel = "SELECT COUNT(DISTINCT id_ordinateur) AS total " +
                                    "FROM ordinateur_etat " +
                                    "WHERE date_etat <= ?::date " +
                                    "AND id_ordinateur NOT IN ( " +
                                    "    SELECT id_ordinateur " +
                                    "    FROM ordinateur_etat " +
                                    "    WHERE date_etat <= ?::date " +
                                    "    AND etat = 'disfonctionnel' " +
                                    ")";
            PreparedStatement stmtF = conn.prepareStatement(sqlFonctionnel);
            stmtF.setString(1, dateRapport);
            stmtF.setString(2, dateRapport);
            ResultSet rsF = stmtF.executeQuery();
            
            int fonctionnel = 0;
            if (rsF.next()) {
                fonctionnel = rsF.getInt("total");
            }
            rsF.close();
            stmtF.close();
            
           
            String sqlDisfonctionnel = "SELECT COUNT(DISTINCT id_ordinateur) AS total " +
                                       "FROM ordinateur_etat " +
                                       "WHERE date_etat <= ?::date " +
                                       "AND etat = 'disfonctionnel'";
            PreparedStatement stmtD = conn.prepareStatement(sqlDisfonctionnel);
            stmtD.setString(1, dateRapport);
            ResultSet rsD = stmtD.executeQuery();
            
            int disfonctionnel = 0;
            if (rsD.next()) {
                disfonctionnel = rsD.getInt("total");
            }
            rsD.close();
            stmtD.close();
            
        
            String sqlPannes = "SELECT type_panne, COUNT(*) AS total, " +
                               "string_agg(observation, ', ') AS observations " +
                               "FROM ordinateur_etat " +
                               "WHERE etat = 'disfonctionnel' " +
                               "AND date_etat <= ?::date " +
                               "AND type_panne IS NOT NULL " +
                               "AND type_panne != '' " +
                               "GROUP BY type_panne " +
                               "ORDER BY total DESC";
            PreparedStatement stmtP = conn.prepareStatement(sqlPannes);
            stmtP.setString(1, dateRapport);
            ResultSet rsP = stmtP.executeQuery();
            
            List<Map<String, Object>> pannes = new ArrayList<>();
            while (rsP.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("type_panne", rsP.getString("type_panne"));
                row.put("total", rsP.getInt("total"));
                row.put("observations", rsP.getString("observations"));
                pannes.add(row);
            }
            rsP.close();
            stmtP.close();
            conn.close();
            
          
            req.setAttribute("dateRapport", dateRapport);
            req.setAttribute("fonctionnel", fonctionnel);
            req.setAttribute("disfonctionnel", disfonctionnel);
            req.setAttribute("pannes", pannes);
            req.setAttribute("total", fonctionnel + disfonctionnel);
            
            req.getRequestDispatcher("/rapport.jsp").forward(req, res);
            
        } catch (Exception e) {
            req.setAttribute("erreur", e.getMessage());
            req.getRequestDispatcher("/rapport.jsp").forward(req, res);
        }
    }
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        doGet(req, res);
    }
}