package entidades;

public class Gato extends Animal {
    
    public Gato() {
        super("um gato");
    }
    
    @Override
    public String som() {
        return "E o gato miau";
    }
}