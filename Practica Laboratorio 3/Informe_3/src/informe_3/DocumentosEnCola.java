package informe_3;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author Julian Perez
 */
public class DocumentosEnCola {
    
    Queue<Archivos> cola = new LinkedList<>();
    Archivos enImpresion = null;
    public void agregarDocumento(Archivos doc){
    cola.add(doc);
    }
 public Archivos getImpresion() {
        return enImpresion;
    }
 public boolean AvanzarImpresion() {
        if (enImpresion == null) {
            if (cola.isEmpty()) {
                return false; //no hay nada
            }
            enImpresion = cola.poll();
        }
        if (enImpresion.imprimiendo()) {
            return true; // sigue imprimiendo
        } else {
            enImpresion = null; // documento terminado, listo para el siguiente
            return false;
        }
 }
 public boolean colaVacia() {
        return cola.isEmpty() && enImpresion == null;
    }
    
}
