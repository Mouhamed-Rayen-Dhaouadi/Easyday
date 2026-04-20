package models;

public class Perssone {
    private int ID;
    private String name;
    private String pass;
    public Perssone(){}
    public Perssone(int ID,String name,String pass){
        this.ID=ID;
        this.name=name;
        this.pass=pass;
    }
    public Perssone(String name,String pass){
        this.name=name;
        this.pass=pass;

    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getPass() {
        return pass;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
}
