public interface Atacable {

    String atacar();

    default String describir() {
        return "Soy un combatiente de la Tierra Media";
    }
}