
import java.util.ArrayList;
public class Playlist{
    private ArrayList<Cancion> Cancion;
    private String nombre;
    private int NumeroCanciones;

    public void agregarCancion(Cancion c){
        Cancion.add(c);
    }

    public int getNumeroCanciones(Cancion c){
      return Cancion.size();
    }

    public double calcularDuracionTotal( ){
        double total = 0;
        for(Cancion p: Cancion){
            total = total + p.getDuración_Canción();
        }
        return total;
    }

    public void mostrarPlaylist(){
        for(Cancion c: Cancion){
    System.out.println("-" + c.getTítulo() + ": " + c.getArtista() + ":" c.getDuración_Canción() + "euros");
        }
    }
}
