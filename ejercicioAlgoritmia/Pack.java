package ejercicioAlgoritmia;
public class Pack<T> {
    private int id;
    private double peso;
    private String destino;
    private T contenido;

    public Pack(int id, double peso, String destino, T contenido) {
        this.id = id;
        this.peso = peso;
        this.destino = destino;
        this.contenido = contenido;
    }

    public int getId() { 
        return id; 
    }

    @Override
    //sobrescribe todo para hacerlo strng y hacerlo bonito 
    public String toString() {
        return "Pack #" + id + " [" + destino + "] Peso: " + peso + "kg - Contenido: " + contenido;
    }
}

// Clases de contenido que usamos como ejemplo
class Electronica {
    private String modelo;
    public Electronica(String modelo) { this.modelo = modelo; }
    @Override
    public String toString() { return "Electrónica (" + modelo + ")"; }
}

class Alimento {
    private String producto;
    public Alimento(String producto) { this.producto = producto; }
    @Override
    public String toString() { return "Alimento (" + producto + ")"; }
}