import java.util.Random;

public class Sauron extends Enemigo {

    public Sauron(String nombre, int vida, int damage) {
        super(nombre, vida, damage, "Jefe Final");
    }

    public Sauron(String nombre) {
        super(nombre, 350, 55, "Jefe Final");
    }

    @Override public String atacar() { return getNombre() + " golpea con la Maza del Señor Oscuro!"; }
    @Override public String habilidadEspecial() { return getNombre() + " usa EL OJO DE SAURON — visión devastadora!"; }
    @Override public String getTipoDisplay() { return "[ Señor Oscuro ]"; }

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
        if (critico) msgs.add("¡EL OJO DE SAURON ARDIÓ — golpe devastador!");
        msgs.add("Daño causado: " + danoCausado);
        msgs.add("Vida de " + objetivo.getNombre() + ": " + objetivo.getVida());
        return msgs.toArray(new String[0]);
    }
}
