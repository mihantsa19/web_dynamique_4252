package servlet;

import model.DBConnection;
import com.google.gson.Gson;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.*;

public class OrdinateurHistoriqueServlet extends HttpServlet {
    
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
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM ordinateur_etat ORDER BY id DESC");
            
            List<Map<String, Object>> historique = new ArrayList<>();
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("id", rs.getInt("id"));
                row.put("id_ordinateur", rs.getInt("id_ordinateur"));
                row.put("etat", rs.getString("etat"));
                row.put("date_etat", rs.getDate("date_etat").toString());
                row.put("observation", rs.getString("observation"));
                historique.add(row);
            }
            
            rs.close();
            stmt.close();
            conn.close();
            
            res.setContentType("application/json");
            res.setCharacterEncoding("UTF-8");
            PrintWriter out = res.getWriter();
            Gson gson = new Gson();
            out.print(gson.toJson(historique));
            
        } catch (Exception e) {
            res.getWriter().println("[]");
        }
    }
}