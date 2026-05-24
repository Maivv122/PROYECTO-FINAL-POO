public class Botiquin extends Item {
    private final int curacion;

    public Botiquin(String nombre, int curacion, int peso, int valor) {
        super(nombre, "Botiquin", peso, valor);
        this.curacion = curacion;
    }

    public int getCuracion() {
        return this.curacion;
    }

    @Override
    public String toString() {
        return getNombre() +
                " | Cura: " + this.curacion +
                " | Peso: " + getPeso() +
                " | Valor: " + getValor();
    }
}