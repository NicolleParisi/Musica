package entidades;

public enum TipoAnimal {
    PINTINHO("um pintinho", "E o pintinho piu"),
    GALO("um galo", "E o galo cocoricó"),
    GALINHA("uma galinha", "E a galinha có"),
    CACHORRO("um cachorro", "E o cachorro auau"),
    GATO("um gato", "E o gato miau");
    
    private final String nome;
    private final String som;
    
    TipoAnimal(String nome, String som) {
        this.nome = nome;
        this.som = som;
    }
    
    public String getNome() {
        return nome;
    }
    
    public String getSom() {
        return som;
    }
    
    public String getVerso() {
        return "Lá em casa tinha " + nome;
    }
}