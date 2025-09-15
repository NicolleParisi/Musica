package entidades;

public class Galinha extends Animal {
    
    public Galinha() {
        super("uma galinha");
    }
    
    @Override
    public String som() {
        return "E a galinha có";
    }
}