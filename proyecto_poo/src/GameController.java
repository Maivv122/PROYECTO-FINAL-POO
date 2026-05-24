import javax.swing.*;
import java.awt.*;

public class GameController {

    private final GameState state;
    private GameScreen view;    // se asigna con setView() tras construir la pantalla
    private final JFrame frame;
    private final JPanel cardPanel;
    private final CardLayout cardLayout;

    public GameController(JFrame frame, JPanel cardPanel, CardLayout cardLayout) {
        this.state      = GameState.get();
        this.frame      = frame;
        this.cardPanel  = cardPanel;
        this.cardLayout = cardLayout;
    }

    public void setView(GameScreen view) {
        this.view = view;
    }


    public void handleAction(int accion) {
        if (!state.getJugador().estaVivo() || state.getEnemigoActual().getVida() <= 0) return;

        state.incrementarTurnos();
        view.logSep();
        view.log("  TURNO " + state.getTurnos());

        switch (accion) {
            case 1 -> {
                String[] r = state.getJugador().atacarConRetorno(state.getEnemigoActual());
                for (String s : r) view.log("  " + s);
            }
            case 2 -> {
                String[] r = state.getJugador().habilidadEspecialConRetorno(state.getEnemigoActual());
                for (String s : r) view.log("  " + s);
            }
            case 3 -> usarElixir();
            case 4 -> {
                String[] r = state.getGandalf().habilidadEspecialConRetorno(state.getEnemigoActual());
                for (String s : r) view.log("  " + s);
            }
            case 5 -> {
                String[] r = state.getAragorn().habilidadEspecialConRetorno(state.getEnemigoActual());
                for (String s : r) view.log("  " + s);
            }
            case 6 -> {
                view.log("  " + state.getJugador().getNombre() + " huyó hacia la Comarca...");
                state.setHuyo(true);
                terminarJuego(false);
                return;
            }
        }

        verificarEnemigo();
        if (!state.getJugador().estaVivo() || !state.hayMasEnemigos()) {
            view.actualizarUI();
            return;
        }

        turnoEnemigo();
        verificarEnemigo();
        view.actualizarUI();
        view.refreshInventoryDisplay();
    }

    private void turnoEnemigo() {
        if (state.getEnemigoActual().getVida() > 0 && state.getJugador().estaVivo()) {
            view.log("\n   TURNO DEL ENEMIGO ");
            String[] r = state.getEnemigoActual().atacarAConRetorno(state.getJugador());
            for (String s : r) view.log("  " + s);
        }
        if (!state.getJugador().estaVivo()) {
            terminarJuego(false);
        }
    }


    private void verificarEnemigo() {
        if (state.getEnemigoActual().getVida() <= 0) {
            int xp  = GameState.randRangePublic(28, 55);
            int pts = GameState.randRangePublic(80, 150);
            state.addPuntuacion(pts);
            view.log("\n  ✦ ¡" + state.getEnemigoActual().getNombre() + " DERROTADO");
            view.log("  +" + xp + " XP  |  +" + pts + " puntos");
            state.getJugador().ganarExperiencia(xp);

            state.avanzarEnemigo();
            if (!state.hayMasEnemigos()) {
                terminarJuego(true);
                return;
            }
            view.log("\n══════════════════════════════════════");
            view.log("  NUEVO ENEMIGO: " + state.getEnemigoActual().getNombre());
            view.log("══════════════════════════════════════");
        }
    }

    // ── Fin de partida ──────────────────────────────────────────────────────────

    public void terminarJuego(boolean victoria) {
        if (victoria) state.addPuntuacion(GameState.randRangePublic(200, 400));
        state.addPuntuacion(state.getJugador().getNivel() * 50);
        state.addPuntuacion(state.getJugador().getExperiencia());

        ScoreManager.registrar(state.getJugador().getNombre(), state.getPuntuacion(), victoria);
        view.setButtonsEnabled(false);

        FinScreen finScreen = new FinScreen(frame, cardPanel, cardLayout, victoria);
        cardPanel.add(finScreen.build(), "fin");
        cardLayout.show(cardPanel, "fin");
    }


    private void usarElixir() {
        Inventario inv = state.getJugador().getInventario();
        if (inv.size() == 0) {
            view.log("  ¡No tienes elixires!");
            return;
        }

        String[] opciones = new String[inv.size()];
        for (int i = 0; i < inv.size(); i++) {
            Item it = inv.getItem(i);
            String desc = it instanceof Botiquin
                ? (it.getNombre() + " (cura " + ((Botiquin) it).getCuracion() + " HP)")
                : it.getNombre();
            opciones[i] = desc;
        }

        Object sel = JOptionPane.showInputDialog(frame, "¿Qué elixir usar?", "Inventario",
            JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        if (sel == null) { view.log("  Cancelado."); return; }

        int idx = 0;
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equals(sel)) { idx = i; break; }
        }

        Item item = inv.usar(idx);
        if (item instanceof Botiquin) {
            int cur = ((Botiquin) item).getCuracion();
            state.getJugador().curar(cur);
            view.log("  " + state.getJugador().getNombre() + " usó " + item.getNombre() + " y recuperó " + cur + " HP");
            view.log("  HP actual: " + state.getJugador().getVida());
        }
    }
}
