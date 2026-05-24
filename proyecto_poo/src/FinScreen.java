import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;


public class FinScreen {

    private final JFrame frame;
    private final JPanel cardPanel;
    private final CardLayout cardLayout;
    private final boolean victoria;
    private final GameState state;

    public FinScreen(JFrame frame, JPanel cardPanel, CardLayout cardLayout, boolean victoria) {
        this.frame      = frame;
        this.cardPanel  = cardPanel;
        this.cardLayout = cardLayout;
        this.victoria   = victoria;
        this.state      = GameState.get();
    }

    public JPanel build() {
        JPanel fin = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                Color c1 = victoria ? new Color(10, 25, 10)  : new Color(25, 5, 5);
                Color c2 = victoria ? new Color(5, 40, 15)   : new Color(40, 5, 5);
                GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), getHeight(), c2);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(60, 80, 40, 80));

        // Título
        String titleText = victoria ? "  VICTORIA  " : "  DERROTA BOBOLON";
        JLabel title = UIComponents.makeLabel(titleText, Font.BOLD, 48,
            victoria ? UIComponents.GOLD : UIComponents.RED_FIRE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 10)));


        String subText = victoria
            ? state.getJugador().getNombre() + " salvó la Tierra Media. ¡El Anillo ha sido destruido!"
            : state.isHuyo()
                ? state.getJugador().getNombre() + " huyó hacia la Comarca... Sauron domina la Tierra Media."
                : state.getJugador().getNombre() + " cayó en la oscuridad. Sauron domina la Tierra Media.";
        JLabel sub = new JLabel("<html><center>" + subText + "</center></html>", SwingConstants.CENTER);
        sub.setFont(new Font("Serif", Font.ITALIC, 18));
        sub.setForeground(UIComponents.TEXT_MAIN);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(sub);
        center.add(Box.createRigidArea(new Dimension(0, 40)));

        // Caja de estadísticas
        JPanel statsBox = buildStatsBox();
        center.add(statsBox);
        center.add(Box.createRigidArea(new Dimension(0, 30)));

        // Top 5 inline
        JLabel lblTop = UIComponents.makeLabel(" TOP 5 CAMPEONES", Font.BOLD, 16, UIComponents.GOLD);
        lblTop.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(lblTop);
        center.add(Box.createRigidArea(new Dimension(0, 10)));

        String[] medals = {"1", "2", "3", " 4.", " 5."};
        ArrayList<ScoreEntry> topScores = ScoreManager.getTopScores();
        for (int i = 0; i < topScores.size(); i++) {
            ScoreEntry s = topScores.get(i);
            boolean esEste = s.getNombre().equals(state.getJugador().getNombre())
                          && s.getPuntuacion() == state.getPuntuacion();
            JLabel row = UIComponents.makeLabel(
                medals[i] + " " + s.getNombre() + " — " + s.getPuntuacion() + " pts" + (esEste ? " ← TÚ" : ""),
                Font.BOLD, 15, i == 0 ? UIComponents.GOLD : UIComponents.TEXT_MAIN);
            row.setAlignmentX(Component.CENTER_ALIGNMENT);
            center.add(row);
        }

        center.add(Box.createRigidArea(new Dimension(0, 30)));
        center.add(buildButtonRow());

        fin.add(center, BorderLayout.CENTER);
        return fin;
    }


    private JPanel buildStatsBox() {
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setOpaque(false);
        box.setMaximumSize(new Dimension(400, 200));
        box.setAlignmentX(Component.CENTER_ALIGNMENT);
        box.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIComponents.BORDER_GOLD, 1),
            new EmptyBorder(20, 30, 20, 30)));

        addStat(box, "Turnos jugados",  String.valueOf(state.getTurnos()));
        addStat(box, "Nivel final",     String.valueOf(state.getJugador().getNivel()));
        addStat(box, "XP acumulada",    state.getJugador().getExperiencia() + "/100");
        addStat(box, "⚔ PUNTUACIÓN FINAL", state.getPuntuacion() + " pts");
        return box;
    }

    private void addStat(JPanel p, String label, String value) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(360, 28));
        row.add(UIComponents.makeLabel(label + ":", Font.PLAIN, 14, UIComponents.TEXT_DIM));
        row.add(UIComponents.makeLabel(value,       Font.BOLD,  15, UIComponents.GOLD));
        p.add(row);
    }


    private JPanel buildButtonRow() {
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnRow.setOpaque(false);
        btnRow.setMaximumSize(new Dimension(500, 60));
        btnRow.setAlignmentX(Component.CENTER_ALIGNMENT);

        UIComponents.MordorButton btnJugarOtra = new UIComponents.MordorButton(
            " JUGAR DE NUEVO", new Color(60, 25, 10), new Color(120, 50, 15));
        btnJugarOtra.setPreferredSize(new Dimension(200, 46));
        btnJugarOtra.addActionListener(e -> {
            cardPanel.add(new MenuScreen(frame, cardPanel, cardLayout).build(), "menu");
            cardLayout.show(cardPanel, "menu");
        });

        UIComponents.MordorButton btnMenu = new UIComponents.MordorButton(
            " MENÚ PRINCIPAL", new Color(30, 20, 50), new Color(70, 50, 100));
        btnMenu.setPreferredSize(new Dimension(200, 46));
        btnMenu.addActionListener(e -> {
            cardPanel.add(new MenuScreen(frame, cardPanel, cardLayout).build(), "menu");
            cardLayout.show(cardPanel, "menu");
        });

        btnRow.add(btnJugarOtra);
        btnRow.add(btnMenu);
        return btnRow;
    }
}
