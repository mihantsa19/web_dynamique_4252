package servlet;

import model.DBConnection;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class OrdinateurEtatServlet extends HttpServlet {
    
  
    private void addCorsHeaders(HttpServletResponse res) {
        res.setHeader("Access-Control-Allow-Origin", "*");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
        res.setHeader("Access-Control-Max-Age", "3600");
    }
    
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        addCorsHeaders(res);
        doPost(req, res);
    }
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        addCorsHeaders(res);
        
        try {
            String idParam = req.getParameter("id_ordinateur");
            if (idParam == null || idParam.trim().isEmpty()) {
                res.getWriter().println("Erreur: id_ordinateur manquant");
                return;
            }
            int idOrdinateur = Integer.parseInt(idParam);
            
            String etat = req.getParameter("etat");
            if (etat == null || etat.trim().isEmpty()) {
                res.getWriter().println("Erreur: etat manquant");
                return;
            }
            
            String date = req.getParameter("date");
            if (date == null || date.trim().isEmpty()) {
                res.getWriter().println("Erreur: date manquante");
                return;
            }
            
            String observation = req.getParameter("observation");
            if (observation == null) observation = "";
            
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO ordinateur_etat (id_ordinateur, etat, date_etat, observation) VALUES (?, ?, ?, ?)"
            );
            stmt.setInt(1, idOrdinateur);
            stmt.setString(2, etat);
            stmt.setDate(3, Date.valueOf(date));
            stmt.setString(4, observation);
            stmt.executeUpdate();
            
            stmt.close();
            conn.close();
            
            res.setContentType("text/plain");
            res.getWriter().println("OK");
            
        } catch (Exception e) {
            res.getWriter().println("Erreur: " + e.getMessage());
        }
    }
}