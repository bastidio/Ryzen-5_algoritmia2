package ejercicioAlgoritmia;

import java.util.HashSet;
import java.util.Set;

public class Deposito {
    private Set<Integer> idsRegistrados = new HashSet<>();

    public void registrarPack(Pack<?> p) {
        if (idsRegistrados.add(p.getId())) {
            System.out.println("EXITO: " + p);
        } else {
            System.err.println("ERROR: ID " + p.getId() + " duplicado.");
        }
    }
}
