public class Cancion {

    private String Título;
    private String Artista;
    private int Duración_Canción;

    public Cancion(String Título, String Artista, int DuraciónCanción) {
        this.Título = Título;
        this.Artista = Artista;
        this.Duración_Canción = Duración_Canción;
    }

    public String getTítulo() {
        return Título;
    }

    public String getArtista() {
        return Artista;
    }

    public int getDuración_Canción() {
        return Duración_Canción;
    }
}
