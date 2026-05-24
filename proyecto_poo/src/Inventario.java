import java.util.ArrayList;

public class Inventario {
    private final ArrayList<Item> items;

    public Inventario() { items = new ArrayList<>(); }

    public void agregar(Item item) { items.add(item); }

    public Item usar(int posicion) {
        if (posicion >= 0 && posicion < items.size()) {
            Item item = items.get(posicion);
            items.remove(posicion);
            return item;
        }
        return null;
    }

    /** Acceso para la GUI */
    public Item getItem(int idx) {
        if (idx >= 0 && idx < items.size()) return items.get(idx);
        return null;
    }

    public int size() { return items.size(); }

    @Override public String toString() {
        if (items.isEmpty()) return "Inventario vacío";
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            texto.append(i).append(". ").append(items.get(i)).append(" ");
        }
        return texto.toString();
    }
}
