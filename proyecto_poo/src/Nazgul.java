import java.util.Random;

public class Nazgul extends Enemigo {

    public Nazgul(String nombre, int vida, int damage) {
        super(nombre, vida, damage, "Nazgul");
    }

    public Nazgul(String nombre) {
        super(nombre, 200, 35, "Nazgul");
    }

    @Override public String atacar() { return getNombre() + " lanza un grito espectral que congela el alma!"; }
    @Override public String habilidadEspecial() { return getNombre() + " usa ALIENTO DE SOMBRA — drena la voluntad!"; }
    @Override public String getTipoDisplay() { return "[ Nazgul ]"; }

    @Override public void atacarA(Personaje objetivo) {
        String[] r = atacarAConRetorno(objetivo);
        for (String s : r) System.out.println(s);
    }

    @Override public String[] atacarAConRetorno(Personaje objetivo) {
        Random rand = new Random();
        int danoCausado = Personaje.calcularDanio(this.damage + rand.nextInt(31), 3);
        boolean critico = danoCausado > this.damage + 20;
        objetivo.setVida(objetivo.getVida() - danoCausado);
        java.util.ArrayList<String> msgs = new java.util.ArrayList<>();
        msgs.add(this.atacar());
        if (critico) msgs.add("¡GRITO ESPECTRAL — daño crítico!");
        msgs.add("Daño causado: " + danoCausado);
        msgs.add("Vida de " + objetivo.getNombre() + ": " + objetivo.getVida());
        return msgs.toArray(new String[0]);
    }
}
