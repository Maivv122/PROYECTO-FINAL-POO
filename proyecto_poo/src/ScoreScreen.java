import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class ScoreScreen {

    private final JFrame frame;
    private final JPanel cardPanel;
    private final CardLayout cardLayout;

    public ScoreScreen(JFrame frame, JPanel cardPanel, CardLayout cardLayout) {
        this.frame      = frame;
        this.cardPanel  = cardPanel;
        this.cardLayout = cardLayout;
    }

    /**  panel de scores  */
    public void build() {
        JPanel scores = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(10, 5, 20),
                    getWidth(), getHeight(), new Color(20, 10, 35));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(50, 100, 50, 100));

        JLabel title = UIComponents.makeLabel("  TABLA DE CAMPEONES  ", Font.BOLD, 36, UIComponents.GOLD);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 40)));

        ArrayList<ScoreEntry> topScores = ScoreManager.getTopScores();
        if (topScores.isEmpty()) {
            JLabel empty = UIComponents.makeLabel("Ningún héroe ha jugado aún...", Font.ITALIC, 20, UIComponents.TEXT_DIM);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            center.add(empty);
        } else {
            String[] medals = {"1", "2", "3", " 4.", " 5."};
            for (int i = 0; i < topScores.size(); i++) {
                ScoreEntry s = topScores.get(i);

                JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
                row.setOpaque(false);
                row.setMaximumSize(new Dimension(600, 50));

                Color posColor = i == 0 ? UIComponents.GOLD
                               : i == 1 ? new Color(192, 192, 192)
                               : i == 2 ? new Color(180, 120, 60)
                               : UIComponents.TEXT_DIM;

                JLabel pos    = UIComponents.makeLabel(medals[i], Font.BOLD, 24, posColor);
                JLabel nombre = UIComponents.makeLabel(s.getNombre(), Font.BOLD, 20, UIComponents.TEXT_MAIN);
                nombre.setPreferredSize(new Dimension(200, 30));
                JLabel pts    = UIComponents.makeLabel(s.getPuntuacion() + " pts", Font.BOLD, 20, UIComponents.GOLD);
                pts.setPreferredSize(new Dimension(120, 30));
                JLabel res    = UIComponents.makeLabel(s.isVictoria() ? "✦ VICTORIA" : "✗ DERROTA",
                    Font.BOLD, 16, s.isVictoria() ? UIComponents.GREEN_LIFE : UIComponents.RED_FIRE);

                row.add(pos);
                row.add(nombre);
                row.add(pts);
                row.add(res);
                center.add(row);

                JSeparator sep = new JSeparator();
                sep.setForeground(new Color(60, 50, 80));
                sep.setMaximumSize(new Dimension(600, 1));
                center.add(sep);
            }
        }

        center.add(Box.createRigidArea(new Dimension(0, 40)));
        UIComponents.MordorButton btnVolver = new UIComponents.MordorButton(
            "← VOLVER AL MENÚ", new Color(40, 30, 60), new Color(80, 60, 100));
        btnVolver.setMaximumSize(new Dimension(240, 44));
        btnVolver.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnVolver.addActionListener(e -> {
            cardPanel.add(new MenuScreen(frame, cardPanel, cardLayout).build(), "menu");
            cardLayout.show(cardPanel, "menu");
        });
        center.add(btnVolver);

        scores.add(center, BorderLayout.CENTER);
        cardPanel.add(scores, "scores");
    }
}
