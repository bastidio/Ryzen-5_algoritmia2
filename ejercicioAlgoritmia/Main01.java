package ejercicioAlgoritmia;


public class Main01 {
    public static void main(String[] args) {
    Deposito uadeLogistica = new Deposito();
    //creamos los packs para probar perrrroooooooo
    Pack<Electronica> p1 = new Pack<>(501, 0.8, "Palermo", new Electronica("iPad"));
    Pack<Electronica> p2 = new Pack<>(502, 0.5, "Belgrano", new Electronica("iPhone"));
    Pack<Alimento> p3 = new Pack<>(501, 1.2, "Recoleta", new Alimento("Queso"));
    Pack<Alimento> p4 = new Pack<>(503, 2.0, "San Telmo", new Alimento("Vino"));
    
    uadeLogistica.registrarPack(p1);  
    uadeLogistica.registrarPack(p2); 
    uadeLogistica.registrarPack(p3); // ID duplicado, error
    uadeLogistica.registrarPack(p4); 
    }
    
    
}