
public class ScoreEntry {
    private final String nombre;
    private final int puntuacion;
    private final boolean victoria;

    public ScoreEntry(String nombre, int puntuacion, boolean victoria) {
        this.nombre = nombre;
        this.puntuacion = puntuacion;
        this.victoria = victoria;
    }

    public String getNombre()    { return nombre; }
    public int getPuntuacion()   { return puntuacion; }
    public boolean isVictoria()  { return victoria; }
}
