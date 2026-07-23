package model;

public class Modele {

    private int id;
    private String value;

    public Modele() {}
    
    public Modele(String value) {
        this.value = value;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}