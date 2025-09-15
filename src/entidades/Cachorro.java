package entidades;

public class Cachorro extends Animal {
    
    public Cachorro() {
        super("um cachorro");
    }
    
    @Override
    public String som() {
        return "E o cachorro auau";
    }
}