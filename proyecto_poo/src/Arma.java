public class Arma extends Item {
    private final int danoExtra;

    public Arma(String nombre, int dano, int peso, int valor) {
        super(nombre, "Arma", peso, valor);
        this.danoExtra = dano;
    }

    @Override
    public String toString() {
        return getNombre() +
                " | Daño extra: " + this.danoExtra +
                " | Peso: " + getPeso() +
                " | Valor: " + getValor();
    }
}