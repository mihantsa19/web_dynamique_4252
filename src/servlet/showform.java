package servlet;

import model.Ordinateur;
import model.DBConnection;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class showform extends HttpServlet {
    
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        // ✅ PAS de vérification - on affiche le formulaire
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM ordinateur WHERE id=?");
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            Ordinateur o = null;
            if (rs.next()) {
                o = new Ordinateur();
                o.setId(rs.getInt("id"));
                o.setMarque(rs.getString("marque"));
                o.setModele(rs.getInt("modele"));
                o.setRam(rs.getInt("ram"));
                o.setProcesseur(rs.getString("processeur"));
                o.setDisquedur(rs.getInt("disquedur"));
            }
            
            rs.close();
            stmt.close();
            conn.close();
            
            req.setAttribute("ordinateur", o);
            req.getRequestDispatcher("/form.jsp").forward(req, res);
            
        } catch (Exception e) {
            res.getWriter().println("Erreur: " + e.getMessage());
        }
    }
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        // ❌ Vérification session obligatoire
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("utilisateur") == null) {
            res.sendRedirect("login.jsp");
            return;
        }
        
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            String marque = req.getParameter("marque");
            int modele = Integer.parseInt(req.getParameter("modele"));
            int ram = Integer.parseInt(req.getParameter("ram"));
            String processeur = req.getParameter("processeur");
            int disquedur = Integer.parseInt(req.getParameter("disquedur"));
            
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                "UPDATE ordinateur SET marque=?, modele=?, ram=?, processeur=?, disquedur=? WHERE id=?"
            );
            stmt.setString(1, marque);
            stmt.setInt(2, modele);
            stmt.setInt(3, ram);
            stmt.setString(4, processeur);
            stmt.setInt(5, disquedur);
            stmt.setInt(6, id);
            stmt.executeUpdate();
            
            stmt.close();
            conn.close();
            
            res.sendRedirect("ordi");
            
        } catch (Exception e) {
            res.getWriter().println("Erreur: " + e.getMessage());
        }
    }
}
