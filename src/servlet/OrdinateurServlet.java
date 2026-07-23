package servlet;

import model.Ordinateur;
import model.DBConnection;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.*;
import com.google.gson.Gson;

public class OrdinateurServlet extends HttpServlet {
    
    
    private void addCorsHeaders(HttpServletResponse res) {
        res.setHeader("Access-Control-Allow-Origin", "*");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
        res.setHeader("Access-Control-Max-Age", "3600");
    }
    
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        addCorsHeaders(res);  
        
        try {
            
            
            String deleteId = req.getParameter("delete");
            if (deleteId != null) {
                
                HttpSession session = req.getSession(false);
                if (session == null || session.getAttribute("utilisateur") == null) {
                    res.sendRedirect("login.jsp");
                    return;
                }
                
                int id = Integer.parseInt(deleteId);
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement("DELETE FROM ordinateur WHERE id=?");
                stmt.setInt(1, id);
                stmt.executeUpdate();
                stmt.close();
                conn.close();
                res.sendRedirect("ordi");
                return;
            }
            
            // ===== /ordi/list = JSON =====
            String path = req.getPathInfo();
            if (path != null && path.equals("/list")) {
                
                Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM ordinateur ORDER BY id");
                
                List<Ordinateur> liste = new ArrayList<>();
                while (rs.next()) {
                    Ordinateur o = new Ordinateur();
                    o.setId(rs.getInt("id"));
                    o.setMarque(rs.getString("marque"));
                    o.setModele(rs.getInt("modele"));
                    o.setRam(rs.getInt("ram"));
                    o.setProcesseur(rs.getString("processeur"));
                    o.setDisquedur(rs.getInt("disquedur"));
                    liste.add(o);
                }
                
                rs.close();
                stmt.close();
                conn.close();
                
                res.setContentType("application/json");
                res.setCharacterEncoding("UTF-8");
                PrintWriter out = res.getWriter();
                Gson gson = new Gson();
                out.print(gson.toJson(liste));
                return;
            }
            
            // ===== LISTE HTML =====
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM ordinateur ORDER BY id");
            
            List<Ordinateur> liste = new ArrayList<>();
            while (rs.next()) {
                Ordinateur o = new Ordinateur();
                o.setId(rs.getInt("id"));
                o.setMarque(rs.getString("marque"));
                o.setModele(rs.getInt("modele"));
                o.setRam(rs.getInt("ram"));
                o.setProcesseur(rs.getString("processeur"));
                o.setDisquedur(rs.getInt("disquedur"));
                liste.add(o);
            }
            
            rs.close();
            stmt.close();
            conn.close();
            
            req.setAttribute("ordinateurs", liste);
            req.getRequestDispatcher("/list.jsp").forward(req, res);
            
        } catch (Exception e) {
            res.getWriter().println("Erreur: " + e.getMessage());
        }
    }
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        addCorsHeaders(res);  // ← AJOUT CORS
        
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("utilisateur") == null) {
            res.sendRedirect("login.jsp");
            return;
        }
        
        try {
            String marque = req.getParameter("marque");
            int modele = Integer.parseInt(req.getParameter("modele"));
            int ram = Integer.parseInt(req.getParameter("ram"));
            String processeur = req.getParameter("processeur");
            int disquedur = Integer.parseInt(req.getParameter("disquedur"));
            
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO ordinateur (marque, modele, ram, processeur, disquedur) VALUES (?,?,?,?,?)"
            );
            stmt.setString(1, marque);
            stmt.setInt(2, modele);
            stmt.setInt(3, ram);
            stmt.setString(4, processeur);
            stmt.setInt(5, disquedur);
            stmt.executeUpdate();
            
            stmt.close();
            conn.close();
            
            res.sendRedirect("ordi");
            
        } catch (Exception e) {
            res.getWriter().println("Erreur: " + e.getMessage());
        }
    }
}