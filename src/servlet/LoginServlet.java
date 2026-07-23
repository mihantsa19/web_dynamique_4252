package servlet;

import model.DBConnection;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        try {
            String login = req.getParameter("login");
            String motpasse = req.getParameter("motpasse");
            
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM utilisateur WHERE login=? AND motpasse=?"
            );
            stmt.setString(1, login);
            stmt.setString(2, motpasse);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                // Connexion réussie
                HttpSession session = req.getSession();
                session.setAttribute("utilisateur", login);
                session.setAttribute("role", rs.getString("role"));
                session.setAttribute("id", rs.getInt("id"));
                
                res.sendRedirect("ordi");
            } else {
                // Connexion échouée
                res.sendRedirect("login.jsp?erreur=1");
            }
            
            rs.close();
            stmt.close();
            conn.close();
            
        } catch (Exception e) {
            res.getWriter().println("Erreur: " + e.getMessage());
        }
    }
}
