import java.util.Random;

public class Orco extends Enemigo {

    public Orco(String nombre, int vida, int damage) {
        super(nombre, vida, damage, "Orco");
    }

    // Constructor original compatible
    public Orco(String nombre) {
        super(nombre, 120, 20, "Orco");
    }

    @Override public String atacar() { return getNombre() + " ataca con su hacha oxidada!"; }
    @Override public String habilidadEspecial() { return getNombre() + " lanza un grito de guerra y embiste!"; }
    @Override public String getTipoDisplay() { return "[ Orco ]"; }

    @Override public void atacarA(Personaje objetivo) {
        String[] r = atacarAConRetorno(objetivo);
        for (String s : r) System.out.println(s);
    }

    @Override public String[] atacarAConRetorno(Personaje objetivo) {
        Random rand = new Random();
        int danoCausado = Personaje.calcularDanio(this.damage + rand.nextInt(21), 3);
        objetivo.setVida(objetivo.getVida() - danoCausado);
        return new String[]{
            this.atacar(),
            "Daño causado: " + danoCausado,
            "Vida de " + objetivo.getNombre() + ": " + objetivo.getVida()
        };
    }
}
