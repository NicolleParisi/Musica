package entidades;

public class Pintinho extends Animal {
    
    public Pintinho() {
        super("um pintinho");
    }
    
    @Override
    public String som() {
        return "E o pintinho piu";
    }
}