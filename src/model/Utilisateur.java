package model;

public class Utilisateur {
    private int id;
    private String login;
    private String motpasse;
    private String role;
    
    public Utilisateur() {}
    
    public Utilisateur(String login, String motpasse, String role) {
        this.login = login;
        this.motpasse = motpasse;
        this.role = role;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getMotpasse() { return motpasse; }
    public void setMotpasse(String motpasse) { this.motpasse = motpasse; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
