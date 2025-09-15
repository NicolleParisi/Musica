package principal;
import entidades.*;

public class App {
    
    public static void main(String[] args) throws Exception {
        Pintinho pintinho = new Pintinho();
        Galo galo = new Galo();
        Galinha galinha = new Galinha();
        Cachorro cachorro = new Cachorro();
        Gato gato = new Gato();
        
        System.out.println(pintinho.verso());
        System.out.println(pintinho.verso());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println();
        
        System.out.println(galo.verso());
        System.out.println(galo.verso());
        System.out.println(galo.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println();
        
        System.out.println(galinha.verso());
        System.out.println(galinha.verso());
        System.out.println(galinha.som());
        System.out.println(galo.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println();
        
        System.out.println(cachorro.verso());
        System.out.println(cachorro.verso());
        System.out.println(cachorro.som());
        System.out.println(galinha.som());
        System.out.println(galo.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println();
        
        System.out.println(gato.verso());
        System.out.println(gato.verso());
        System.out.println(gato.som());
        System.out.println(cachorro.som());
        System.out.println(galinha.som());
        System.out.println(galo.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
        System.out.println(pintinho.som());
    }
}
