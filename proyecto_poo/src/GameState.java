import java.util.ArrayList;
import java.util.Random;

public class GameState {

    private Jugador jugador;
    private Guerrero aragorn;
    private Mago gandalf;
    private ArrayList<Personaje> enemigos;

    private int enemigoIdx       = 0;
    private Personaje enemigoActual;
    private int turnos           = 0;
    private boolean huyo         = false;
    private int puntuacion       = 0;
    private int vidaInicialJugador;

    private static GameState instancia;

    private GameState() {}

    public static GameState get() {
        if (instancia == null) instancia = new GameState();
        return instancia;
    }


    public void iniciar(String nombreHobbit) {
        Random rand = new Random();

        int vidaJugador  = randRange(250, 380);
        int danoJugador  = randRange(30, 55);
        vidaInicialJugador = vidaJugador;

        jugador = new Jugador(nombreHobbit, vidaJugador, danoJugador, 1);
        jugador.equiparItemSilencioso(new Botiquin("Elixir de Vida",  randRange(50, 80), 1, 50));
        jugador.equiparItemSilencioso(new Botiquin("Agua de Vida",    randRange(30, 55), 1, 30));
        jugador.equiparItemSilencioso(new Botiquin("Hierba Curadora", randRange(20, 40), 1, 20));

        aragorn = new Guerrero("Aragorn",           randRange(240, 320), randRange(40, 65));
        gandalf = new Mago("Gandalf el Blanco",     randRange(190, 260), randRange(50, 75));

        enemigos = new ArrayList<>();
        enemigos.add(new Orco("Lurtz",                         randRange(100, 160), randRange(15, 30)));
        enemigos.add(new Orco("Gothmog",                       randRange(110, 170), randRange(18, 33)));
        enemigos.add(new Nazgul("El Rey Brujo",                randRange(180, 250), randRange(30, 50)));
        enemigos.add(new Sauron("Sauron el Señor Oscuro",      randRange(300, 420), randRange(45, 70)));

        enemigoIdx    = 0;
        enemigoActual = enemigos.get(0);
        turnos        = 0;
        huyo          = false;
        puntuacion    = 0;
    }



    public Jugador getJugador()               { return jugador; }
    public Guerrero getAragorn()              { return aragorn; }
    public Mago getGandalf()                  { return gandalf; }
    public ArrayList<Personaje> getEnemigos() { return enemigos; }
    public Personaje getEnemigoActual()       { return enemigoActual; }
    public int getEnemigoIdx()                { return enemigoIdx; }
    public int getTurnos()                    { return turnos; }
    public boolean isHuyo()                   { return huyo; }
    public int getPuntuacion()                { return puntuacion; }
    public int getVidaInicialJugador()        { return vidaInicialJugador; }

    public void setEnemigoActual(Personaje e) { enemigoActual = e; }
    public void incrementarTurnos()           { turnos++; }
    public void setHuyo(boolean h)            { huyo = h; }
    public void addPuntuacion(int pts)        { puntuacion += pts; }
    public void avanzarEnemigo() {
        enemigoIdx++;
        if (enemigoIdx < enemigos.size()) {
            enemigoActual = enemigos.get(enemigoIdx);
        }
    }

    public boolean hayMasEnemigos() {
        return enemigoIdx < enemigos.size();
    }


    private static int randRange(int min, int max) {
        return min + new Random().nextInt(max - min + 1);
    }

    public static int randRangePublic(int min, int max) {
        return randRange(min, max);
    }
}
