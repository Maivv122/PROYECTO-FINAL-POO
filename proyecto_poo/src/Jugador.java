import java.util.Random;

public class Jugador extends Personaje implements Atacable, Curable {

    private int nivel;
    private int experiencia;
    private final Inventario inventario;

    public Jugador(String nombre, int vida, int damage, int nivel) {
        super(nombre, vida, damage);
        this.nivel = nivel;
        this.experiencia = 0;
        this.inventario = new Inventario();
    }

    public int getNivel()       { return this.nivel; }
    public int getExperiencia() { return this.experiencia; }
    public Inventario getInventario() { return this.inventario; }

    /** Versión con print para consola */
    public void equiparItem(Item item) {
        this.inventario.agregar(item);
        System.out.println("  " + getNombre() + " agregó al inventario: " + item.getNombre());
    }

    /** Versión silenciosa para GUI (sin print) */
    public void equiparItemSilencioso(Item item) {
        this.inventario.agregar(item);
    }

    public void ganarExperiencia(int xp) {
        this.experiencia += xp;
        System.out.println("  +" + xp + " XP! (" + this.experiencia + "/100)");
        if (this.experiencia >= 100) {
            this.nivel++;
            this.experiencia -= 100;
            this.damage += 10;
            System.out.println("  ¡" + getNombre() + " SUBIÓ AL NIVEL " + this.nivel + "!");
            System.out.println("  Su daño aumentó a " + this.damage + "!");
        }
    }

    @Override public String atacar() {
        return getNombre() + " (Nv." + this.nivel + ") ataca con Dardo!";
    }

    @Override public String habilidadEspecial() { return ""; }

    /** Ataque con retorno de strings (GUI) */
    public String[] atacarConRetorno(Personaje objetivo) {
        Random rand = new Random();
        int danoCausado = Personaje.calcularDanio(this.damage + rand.nextInt(51), 5);
        boolean critico = danoCausado > this.damage + 35;
        objetivo.setVida(objetivo.getVida() - danoCausado);
        java.util.ArrayList<String> msgs = new java.util.ArrayList<>();
        msgs.add(atacar());
        if (critico) msgs.add("¡GOLPE CRÍTICO de " + getNombre() + "!");
        msgs.add("Daño causado: " + danoCausado);
        msgs.add("Vida de " + objetivo.getNombre() + ": " + objetivo.getVida());
        return msgs.toArray(new String[0]);
    }

    /** Ataque con target para consola */
    public String atacar(Personaje objetivo) {
        String[] r = atacarConRetorno(objetivo);
        StringBuilder sb = new StringBuilder();
        for (String s : r) sb.append(s).append("\n");
        return sb.toString().trim();
    }

    /** Habilidad especial con retorno (GUI) */
    public String[] habilidadEspecialConRetorno(Personaje objetivo) {
        int danoCausado = Personaje.calcularDanio(this.damage * 2, 5);
        objetivo.setVida(objetivo.getVida() - danoCausado);
        return new String[]{
            getNombre() + " usa EL PODER DEL ANILLO!",
            "Daño causado: " + danoCausado,
            "Vida de " + objetivo.getNombre() + ": " + objetivo.getVida()
        };
    }

    public String habilidadEspecial(Personaje objetivo) {
        String[] r = habilidadEspecialConRetorno(objetivo);
        StringBuilder sb = new StringBuilder();
        for (String s : r) sb.append(s).append("\n");
        return sb.toString().trim();
    }

    @Override public void curar(int cantidad) {
        setVida(getVida() + cantidad);
        System.out.println("  " + getNombre() + " usó un elixir y recuperó " + cantidad + " de vida.");
        System.out.println("  Vida actual: " + getVida());
    }

    @Override public boolean estaVivo() { return this.isEstaVivo(); }

    @Override public String toString() {
        return getNombre() + " | Nv." + this.nivel + " | Vida: " + getVida() + " | XP: " + this.experiencia + "/100 | Daño: " + this.damage;
    }
}
