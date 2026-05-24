public class Item {
    private final String nombre;
    private final String tipo;
    private final int peso;
    private final int valor;

    public Item(String nombre, String tipo, int peso, int valor) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.peso = peso;
        this.valor = valor;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getTipo() {
        return this.tipo;
    }

    public int getPeso() {
        return this.peso;
    }

    public int getValor() {
        return this.valor;
    }

    @Override
    public String toString() {
        return "[" + this.tipo + "] " + this.nombre +
                " | Valor: " + this.valor +
                " | Peso: " + this.peso;
    }
}