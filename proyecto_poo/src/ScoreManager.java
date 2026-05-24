import java.util.ArrayList;

public class ScoreManager {

    private static final int MAX_SCORES = 5;
    private static ArrayList<ScoreEntry> topScores = new ArrayList<>();

    public static void registrar(String nombre, int puntuacion, boolean victoria) {
        topScores.add(new ScoreEntry(nombre, puntuacion, victoria));
        topScores.sort((a, b) -> b.getPuntuacion() - a.getPuntuacion());
        if (topScores.size() > MAX_SCORES) {
            topScores = new ArrayList<>(topScores.subList(0, MAX_SCORES));
        }
    }

    public static ArrayList<ScoreEntry> getTopScores() {
        return topScores;
    }

    public static boolean isEmpty() {
        return topScores.isEmpty();
    }
}
