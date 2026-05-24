import java.util.Random;

public abstract class Personaje {
    private final String nombre;
    private int vida;
    private final int vidaMax;
    protected int damage;
    private boolean estaVivo;
    private static int totalPersonajes = 0;

    public Personaje(String nombre, int vida, int damage) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMax = vida;
        this.damage = damage;
        this.estaVivo = true;
        totalPersonajes++;
    }

    public String getNombre()           { return this.nombre; }
    public int getVida()                { return this.vida; }
    public int getVidaMax()             { return this.vidaMax; }
    public boolean isEstaVivo()         { return this.estaVivo; }
    public static int getTotalPersonajes() { return totalPersonajes; }

    public String getTipoDisplay()      { return getClass().getSimpleName(); }

    public void setVida(int vida) {
        if (vida <= 0) { this.vida = 0; this.estaVivo = false; }
        else           { this.vida = vida; }
    }

    public static int calcularDanio(int ataque, int defensa) {
        return Math.max(0, ataque - defensa);
    }

    public abstract String atacar();
    public abstract String habilidadEspecial();


    public void atacarA(Personaje objetivo) {
        String[] r = atacarAConRetorno(objetivo);
        for (String s : r) System.out.println(s);
    }

    public String[] atacarAConRetorno(Personaje objetivo) {
        Random rand = new Random();
        int danoCausado = calcularDanio(this.damage + rand.nextInt(51), 5);
        objetivo.setVida(objetivo.getVida() - danoCausado);
        return new String[]{
            this.atacar(),
            "Daño causado: " + danoCausado,
            "Vida de " + objetivo.getNombre() + ": " + objetivo.getVida()
        };
    }

    @Override
    public String toString() {
        return this.nombre + " | Vida: " + this.vida + " | Vivo: " + this.estaVivo;
    }
}
