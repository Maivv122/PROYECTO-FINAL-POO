import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;


public class MenuScreen {

    private final JFrame frame;
    private final JPanel cardPanel;
    private final CardLayout cardLayout;

    public MenuScreen(JFrame frame, JPanel cardPanel, CardLayout cardLayout) {
        this.frame      = frame;
        this.cardPanel  = cardPanel;
        this.cardLayout = cardLayout;
    }

    public JPanel build() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(10, 5, 20),
                    getWidth(), getHeight(), new Color(40, 10, 10));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        panel.add(buildCenter(), BorderLayout.CENTER);
        panel.add(buildTopScoresSidebar(), BorderLayout.EAST);
        return panel;
    }


    private JPanel buildCenter() {
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(60, 80, 40, 80));

        JLabel title = new JLabel("  RPG DE MORDOR  ", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 48));
        title.setForeground(UIComponents.GOLD);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(title);

        JLabel sub = new JLabel("El Señor de los Anillos", SwingConstants.CENTER);
        sub.setFont(new Font("Serif", Font.ITALIC, 20));
        sub.setForeground(UIComponents.TEXT_DIM);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(sub);
        center.add(Box.createRigidArea(new Dimension(0, 50)));

        JLabel lblName = UIComponents.makeLabel("Nombre de tu Hobbit:", Font.BOLD, 16, UIComponents.TEXT_MAIN);
        lblName.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(lblName);
        center.add(Box.createRigidArea(new Dimension(0, 10)));

        JTextField nameField = new JTextField("Frodo Bolson", 20);
        nameField.setMaximumSize(new Dimension(300, 40));
        nameField.setFont(new Font("Serif", Font.PLAIN, 16));
        nameField.setBackground(UIComponents.BG_CARD);
        nameField.setForeground(UIComponents.TEXT_MAIN);
        nameField.setCaretColor(UIComponents.GOLD);
        nameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIComponents.BORDER_GOLD, 1),
            new EmptyBorder(5, 10, 5, 10)));
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(nameField);
        center.add(Box.createRigidArea(new Dimension(0, 30)));


        UIComponents.MordorButton btnJugar = new UIComponents.MordorButton(
            "    COMENZAR LA AVENTURA   ", new Color(80, 30, 10), new Color(140, 50, 15));
        btnJugar.setFont(new Font("Serif", Font.BOLD, 18));
        btnJugar.setMaximumSize(new Dimension(360, 52));
        btnJugar.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(btnJugar);
        center.add(Box.createRigidArea(new Dimension(0, 15)));

        UIComponents.MordorButton btnScores = new UIComponents.MordorButton(
            "    VER TOP 5    ", new Color(40, 30, 10), new Color(80, 60, 10));
        btnScores.setFont(new Font("Serif", Font.BOLD, 16));
        btnScores.setMaximumSize(new Dimension(360, 44));
        btnScores.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(btnScores);
        center.add(Box.createRigidArea(new Dimension(0, 15)));

        UIComponents.MordorButton btnSalir = new UIComponents.MordorButton(
            "  ✕  SALIR  ", new Color(30, 20, 35), new Color(60, 40, 60));
        btnSalir.setFont(new Font("Serif", Font.BOLD, 14));
        btnSalir.setMaximumSize(new Dimension(360, 40));
        btnSalir.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(btnSalir);


        center.add(Box.createRigidArea(new Dimension(0, 40)));
        JLabel quote = new JLabel(
            "<html><center><i>\"Un anillo para gobernarlos a todos, uno para encontrarlos,<br>"
            + "uno para atraerlos a todos y en la oscuridad atarlos.\"</i></center></html>",
            SwingConstants.CENTER);
        quote.setFont(new Font("Serif", Font.ITALIC, 13));
        quote.setForeground(UIComponents.TEXT_DIM);
        quote.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(quote);

        btnJugar.addActionListener(e -> {
            String nombre = nameField.getText().trim();
            if (nombre.isEmpty()) nombre = "Frodo Bolson";

            GameState.get().iniciar(nombre);

            GameController controller = new GameController(frame, cardPanel, cardLayout);
            GameScreen gameScreen     = new GameScreen(frame, cardPanel, cardLayout, controller);
            controller.setView(gameScreen);
            gameScreen.build();
            cardLayout.show(cardPanel, "game");
        });

        btnScores.addActionListener(e -> {
            new ScoreScreen(frame, cardPanel, cardLayout).build();
            cardLayout.show(cardPanel, "scores");
        });

        btnSalir.addActionListener(e -> System.exit(0));

        return center;
    }


    private JPanel buildTopScoresSidebar() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(20, 15, 35, 200));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(60, 20, 40, 30));
        panel.setPreferredSize(new Dimension(220, 0));

        JLabel lbl = UIComponents.makeLabel("TOP 5", Font.BOLD, 18, UIComponents.GOLD);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lbl);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));

        if (ScoreManager.isEmpty()) {
            JLabel empty = new JLabel(
                "<html><center><i>Aún no hay<br>héroes registrados</i></center></html>");
            empty.setFont(new Font("Serif", Font.ITALIC, 13));
            empty.setForeground(UIComponents.TEXT_DIM);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(empty);
        } else {
            String[] medals = {"1", "2", "3", "4", "5"};
            java.util.ArrayList<ScoreEntry> scores = ScoreManager.getTopScores();
            for (int i = 0; i < scores.size(); i++) {
                ScoreEntry s = scores.get(i);
                JLabel entry = new JLabel(
                    "<html>" + medals[i] + " <b>" + s.getNombre() + "</b><br>"
                    + "&nbsp;&nbsp;&nbsp;" + s.getPuntuacion() + " pts "
                    + (s.isVictoria() ? "✦" : "✗") + "</html>");
                entry.setFont(new Font("Serif", Font.PLAIN, 13));
                entry.setForeground(s.isVictoria() ? UIComponents.GOLD : UIComponents.TEXT_DIM);
                entry.setAlignmentX(Component.LEFT_ALIGNMENT);
                entry.setBorder(new EmptyBorder(0, 0, 8, 0));
                panel.add(entry);
            }
        }
        return panel;
    }
}
