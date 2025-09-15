package entidades;

public class Galo extends Animal {
    
    public Galo() {
        super("um galo");
    }
    
    @Override
    public String som() {
        return "E o galo cocoricó";
    }
}