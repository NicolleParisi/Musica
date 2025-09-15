package entidades;

public abstract class Animal {
    private String nome;
    
    public Animal(String nome) {
        this.nome = nome;
    }
    
    public String getNome() {
        return nome;
    }
    
    public abstract String som();
    
    public String verso() {
        return "Lá em casa tinha " + getNome();
    }
}