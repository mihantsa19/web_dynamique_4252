package model;

public class Ordinateur {
    private int id;
    private String marque;
    private int modele;
    private int ram;
    private String processeur;
    private int disquedur;
    
    public Ordinateur() {}
    
    public Ordinateur(String marque, int modele, int ram, String processeur, int disquedur) {
        this.marque = marque;
        this.modele = modele;
        this.ram = ram;
        this.processeur = processeur;
        this.disquedur = disquedur;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }
    public int getModele() { return modele; }
    public void setModele(int modele) { this.modele = modele; }
    public int getRam() { return ram; }
    public void setRam(int ram) { this.ram = ram; }
    public String getProcesseur() { return processeur; }
    public void setProcesseur(String processeur) { this.processeur = processeur; }
    public int getDisquedur() { return disquedur; }
    public void setDisquedur(int disquedur) { this.disquedur = disquedur; }
}