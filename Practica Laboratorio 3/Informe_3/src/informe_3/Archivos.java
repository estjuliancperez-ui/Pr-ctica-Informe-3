
package informe_3;

/**
 *
 * @author Julian Perez
 */
public class Archivos {
    
    String nombre;
    int paginas;
    int PagAct=0;
    
    //Clase simple para documento
    public Archivos(String nombre, int paginas) {
            this.nombre = nombre;
            this.paginas = paginas;
        }
    
    //Imprime cuando aun quedan paginas
    public boolean imprimiendo(){
        
        if (PagAct < paginas){
           PagAct++;
           return true;
        }
        return false;
    }
    
    public boolean terminado() {
        return PagAct >= paginas;
    }

    public String getProgreso() {
        return "Página " + PagAct + " de " + paginas + " - Documento: " + nombre;
    }
}

    
    
