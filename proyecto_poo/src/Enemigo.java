public abstract class Enemigo extends Personaje {
    private final String tipo;

    public Enemigo(String nombre, int vida, int damage, String tipo) {
        super(nombre, vida, damage);
        this.tipo = tipo;
    }

    @Override public String toString() {
        return getNombre() + " [" + this.tipo + "] | Vida: " + getVida();
    }
}
