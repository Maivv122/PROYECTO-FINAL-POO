import java.util.Random;

public class Guerrero extends Personaje implements Atacable {

    public Guerrero(String nombre, int vida, int damage) {
        super(nombre, vida, damage);
    }

    @Override public String atacar() { return getNombre() + " golpea con su espada élfica!"; }
    @Override public String habilidadEspecial() { return ""; }
    @Override public String describir() { return Atacable.super.describir(); }

    public String[] habilidadEspecialConRetorno(Personaje objetivo) {
        int danoCausado = Personaje.calcularDanio(this.damage * 2, 3);
        objetivo.setVida(objetivo.getVida() - danoCausado);
        return new String[]{
            getNombre() + " usa TORBELLINO DE GONDOR!",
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

    @Override public void atacarA(Personaje objetivo) {
        String[] r = atacarAConRetorno(objetivo);
        for (String s : r) System.out.println(s);
    }

    @Override public String[] atacarAConRetorno(Personaje objetivo) {
        Random rand = new Random();
        int danoCausado = Personaje.calcularDanio(this.damage + rand.nextInt(51), 3);
        boolean critico = danoCausado > this.damage + 40;
        objetivo.setVida(objetivo.getVida() - danoCausado);
        java.util.ArrayList<String> msgs = new java.util.ArrayList<>();
        msgs.add(this.atacar());
        if (critico) msgs.add("¡GOLPE CRÍTICO de " + getNombre() + "!");
        msgs.add("Daño causado: " + danoCausado);
        msgs.add("Vida de " + objetivo.getNombre() + ": " + objetivo.getVida());
        return msgs.toArray(new String[0]);
    }

    @Override public String toString() {
        return getNombre() + " [Guerrero] | Vida: " + getVida() + " | Daño: " + this.damage;
    }
}
