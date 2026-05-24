import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class GameScreen {

    private final JFrame frame;
    private final JPanel cardPanel;
    private final CardLayout cardLayout;
    private final GameController controller;
    private final GameState state;

    private UIComponents.HealthBar hpJugador, hpAragorn, hpGandalf, hpEnemigo;
    private JLabel lblNombreEnemigo, lblNivelJugador, lblXP, lblTurnos, lblPuntuacion;
    private JLabel lblEnemigoTipo;
    private JButton[] actionButtons;
    private JTextArea logArea;
    private JPanel invDisplayPanel;

    public GameScreen(JFrame frame, JPanel cardPanel, CardLayout cardLayout,
                      GameController controller) {
        this.frame       = frame;
        this.cardPanel   = cardPanel;
        this.cardLayout  = cardLayout;
        this.controller  = controller;
        this.state       = GameState.get();
    }

    public void build() {
        JPanel gamePanel = new JPanel(new BorderLayout(10, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, UIComponents.BG_DARK,
                    getWidth(), getHeight(), new Color(25, 8, 8));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gamePanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        gamePanel.add(buildTopBar(),    BorderLayout.NORTH);
        gamePanel.add(buildLeftPanel(), BorderLayout.WEST);
        gamePanel.add(buildLogPanel(),  BorderLayout.CENTER);
        gamePanel.add(buildRightPanel(),BorderLayout.EAST);

        cardPanel.add(gamePanel, "game");

        printWelcome();
        actualizarUI();
    }


    private JPanel buildTopBar() {
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        topBar.setOpaque(false);

        lblNivelJugador = UIComponents.makeLabel("Nivel: 1", Font.BOLD, 14, UIComponents.GOLD);
        lblXP           = UIComponents.makeLabel("XP: 0/100", Font.PLAIN, 13, UIComponents.TEXT_DIM);
        lblTurnos       = UIComponents.makeLabel("Turnos: 0", Font.PLAIN, 13, UIComponents.TEXT_DIM);
        lblPuntuacion   = UIComponents.makeLabel("⚔ 0 pts", Font.BOLD, 15, UIComponents.GOLD);

        topBar.add(UIComponents.makeLabel("⚔ RPG DE MORDOR", Font.BOLD, 18, UIComponents.GOLD));
        topBar.add(Box.createRigidArea(new Dimension(30, 0)));
        topBar.add(lblNivelJugador);
        topBar.add(lblXP);
        topBar.add(lblTurnos);
        topBar.add(lblPuntuacion);
        return topBar;
    }

    private JPanel buildLeftPanel() {
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setOpaque(false);
        left.setPreferredSize(new Dimension(220, 0));

        // Card enemigo
        JPanel enemyCard = UIComponents.buildCard("☠ ENEMIGO", UIComponents.RED_FIRE);
        lblNombreEnemigo = UIComponents.makeLabel(state.getEnemigoActual().getNombre(),
            Font.BOLD, 14, UIComponents.RED_FIRE);
        lblNombreEnemigo.setAlignmentX(Component.LEFT_ALIGNMENT);
        enemyCard.add(lblNombreEnemigo);

        lblEnemigoTipo = UIComponents.makeLabel(state.getEnemigoActual().getTipoDisplay(),
            Font.ITALIC, 12, UIComponents.TEXT_DIM);
        lblEnemigoTipo.setAlignmentX(Component.LEFT_ALIGNMENT);
        enemyCard.add(lblEnemigoTipo);

        hpEnemigo = new UIComponents.HealthBar("HP",
            state.getEnemigoActual().getVida(), state.getEnemigoActual().getVidaMax(),
            UIComponents.RED_FIRE);
        hpEnemigo.setMaximumSize(new Dimension(200, 40));
        hpEnemigo.setAlignmentX(Component.LEFT_ALIGNMENT);
        enemyCard.add(Box.createRigidArea(new Dimension(0, 6)));
        enemyCard.add(hpEnemigo);
        left.add(enemyCard);
        left.add(Box.createRigidArea(new Dimension(0, 10)));

        JPanel playerCard = UIComponents.buildCard(" " + state.getJugador().getNombre(),
            UIComponents.GOLD);
        hpJugador = new UIComponents.HealthBar("HP",
            state.getJugador().getVida(), state.getVidaInicialJugador(),
            UIComponents.GREEN_LIFE);
        hpJugador.setMaximumSize(new Dimension(200, 40));
        hpJugador.setAlignmentX(Component.LEFT_ALIGNMENT);
        playerCard.add(hpJugador);
        left.add(playerCard);
        left.add(Box.createRigidArea(new Dimension(0, 10)));

        JPanel alliesCard = UIComponents.buildCard("🛡 ALIADOS", UIComponents.BLUE_MAGIC);
        hpAragorn = new UIComponents.HealthBar("Aragorn",
            state.getAragorn().getVida(), state.getAragorn().getVidaMax(),
            UIComponents.BLUE_MAGIC);
        hpAragorn.setMaximumSize(new Dimension(200, 40));
        hpAragorn.setAlignmentX(Component.LEFT_ALIGNMENT);
        alliesCard.add(hpAragorn);
        alliesCard.add(Box.createRigidArea(new Dimension(0, 5)));

        hpGandalf = new UIComponents.HealthBar("Gandalf",
            state.getGandalf().getVida(), state.getGandalf().getVidaMax(),
            new Color(140, 180, 255));
        hpGandalf.setMaximumSize(new Dimension(200, 40));
        hpGandalf.setAlignmentX(Component.LEFT_ALIGNMENT);
        alliesCard.add(hpGandalf);
        left.add(alliesCard);
        left.add(Box.createRigidArea(new Dimension(0, 10)));

        // Card inventario
        JPanel invCard = UIComponents.buildCard(" INVENTARIO", UIComponents.GOLD_DARK);
        invCard.add(buildInventoryPanel());
        left.add(invCard);

        return left;
    }


    private JScrollPane buildLogPanel() {
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setBackground(new Color(12, 9, 20));
        logArea.setForeground(UIComponents.TEXT_MAIN);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);
        logArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(logArea);
        scroll.setBorder(BorderFactory.createLineBorder(UIComponents.BORDER_GOLD, 1));
        scroll.getViewport().setBackground(new Color(12, 9, 20));
        return scroll;
    }


    private JPanel buildRightPanel() {
        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setOpaque(false);
        right.setPreferredSize(new Dimension(210, 0));
        right.setBorder(new EmptyBorder(5, 5, 5, 5));

        JLabel lblAcciones = UIComponents.makeLabel(" ACCIONES", Font.BOLD, 16, UIComponents.GOLD);
        lblAcciones.setAlignmentX(Component.CENTER_ALIGNMENT);
        right.add(lblAcciones);
        right.add(Box.createRigidArea(new Dimension(0, 12)));

        String[][] actions = {
            {" Atacar",                "Ataque básico con Dardo"},
            {" Poder del Anillo",      "Habilidad especial de " + state.getJugador().getNombre()},
            {" Usar Elixir",           "Curarse del inventario"},
            {" Tormenta de Istari",    "Gandalf usa su hechizo"},
            {" Torbellino de Gondor",  "Aragorn ataque especial"},
            {" Escapar a la Comarca",  "Huir del combate"}
        };

        Color[] bases  = {UIComponents.RED_DARK, new Color(50,20,80), new Color(20,60,20),
                          new Color(20,30,80),   new Color(60,40,10), new Color(30,30,30)};
        Color[] hovers = {UIComponents.RED_FIRE, new Color(90,30,140), new Color(30,100,40),
                          new Color(30,60,140),  new Color(100,70,15), new Color(80,70,80)};

        actionButtons = new JButton[actions.length];
        for (int i = 0; i < actions.length; i++) {
            final int idx = i;
            UIComponents.MordorButton btn = new UIComponents.MordorButton(
                actions[i][0], bases[i], hovers[i]);
            btn.setToolTipText(actions[i][1]);
            btn.setMaximumSize(new Dimension(200, 48));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.addActionListener(e -> controller.handleAction(idx + 1));
            actionButtons[i] = btn;
            right.add(btn);
            right.add(Box.createRigidArea(new Dimension(0, 8)));
        }
        return right;
    }


    private JPanel buildInventoryPanel() {
        invDisplayPanel = new JPanel();
        invDisplayPanel.setLayout(new BoxLayout(invDisplayPanel, BoxLayout.Y_AXIS));
        invDisplayPanel.setOpaque(false);
        refreshInventoryDisplay();
        return invDisplayPanel;
    }

    public void refreshInventoryDisplay() {
        if (invDisplayPanel == null) return;
        invDisplayPanel.removeAll();
        Inventario inv = state.getJugador().getInventario();
        if (inv.size() == 0) {
            invDisplayPanel.add(UIComponents.makeLabel("Vacío", Font.ITALIC, 12, UIComponents.TEXT_DIM));
        } else {
            for (int i = 0; i < inv.size(); i++) {
                Item item = inv.getItem(i);
                String desc = item instanceof Botiquin
                    ? ("🧪 " + item.getNombre() + " +" + ((Botiquin) item).getCuracion())
                    : item.getNombre();
                invDisplayPanel.add(UIComponents.makeLabel(desc, Font.PLAIN, 12, UIComponents.GREEN_LIFE));
            }
        }
        invDisplayPanel.revalidate();
        invDisplayPanel.repaint();
    }

    public void log(String msg) {
        logArea.append(msg + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    public void logSep() {
        log("────────────────────────────────────────────");
    }



    public void actualizarUI() {
        hpJugador.update(state.getJugador().getVida(), state.getVidaInicialJugador());
        hpAragorn.update(state.getAragorn().getVida(), state.getAragorn().getVidaMax());
        hpGandalf.update(state.getGandalf().getVida(), state.getGandalf().getVidaMax());
        hpEnemigo.update(state.getEnemigoActual().getVida(), state.getEnemigoActual().getVidaMax());
        lblNombreEnemigo.setText(state.getEnemigoActual().getNombre());
        lblEnemigoTipo.setText(state.getEnemigoActual().getTipoDisplay());
        lblNivelJugador.setText("Nivel: " + state.getJugador().getNivel());
        lblXP.setText("XP: " + state.getJugador().getExperiencia() + "/100");
        lblTurnos.setText("Turnos: " + state.getTurnos());
        lblPuntuacion.setText("⚔ " + state.getPuntuacion() + " pts");
    }

    public void setButtonsEnabled(boolean enabled) {
        if (actionButtons != null)
            for (JButton b : actionButtons) b.setEnabled(enabled);
    }

    private void printWelcome() {
        log("══════════════════════════════════════");
        log("  ¡Bienvenido, " + state.getJugador().getNombre() + "!");
        log("  La Tierra Media necesita tu ayuda.");
        log("══════════════════════════════════════");
        log("  ALIADOS: Aragorn (Guerrero) y Gandalf (Mago)");
        log("  ENEMIGOS: " + state.getEnemigos().size() + " criaturas de Mordor te esperan");
        log("══════════════════════════════════════");
        log("\n  PRIMER ENEMIGO: " + state.getEnemigoActual().getNombre());
        logSep();
    }
}
