import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class UIComponents {

    public static final Color BG_DARK     = new Color(10, 8, 15);
    public static final Color BG_PANEL    = new Color(18, 14, 28);
    public static final Color BG_CARD     = new Color(25, 20, 40);
    public static final Color GOLD        = new Color(212, 175, 55);
    public static final Color GOLD_DARK   = new Color(140, 110, 20);
    public static final Color RED_FIRE    = new Color(200, 40, 20);
    public static final Color RED_DARK    = new Color(120, 20, 10);
    public static final Color GREEN_LIFE  = new Color(40, 180, 60);
    public static final Color BLUE_MAGIC  = new Color(60, 120, 220);
    public static final Color TEXT_MAIN   = new Color(230, 215, 180);
    public static final Color TEXT_DIM    = new Color(140, 120, 90);
    public static final Color BORDER_GOLD = new Color(180, 140, 40);


    public static class MordorButton extends JButton {
        private final Color baseColor;
        private final Color hoverColor;
        private boolean hovered = false;

        public MordorButton(String text, Color base, Color hover) {
            super(text);
            this.baseColor  = base;
            this.hoverColor = hover;
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setForeground(TEXT_MAIN);
            setFont(new Font("Serif", Font.BOLD, 14));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(hovered ? hoverColor : baseColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
            g2.setColor(BORDER_GOLD);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
            g2.dispose();
            super.paintComponent(g);
        }
    }


    public static class HealthBar extends JPanel {
        private int current, max;
        private final Color barColor;
        private final String label;

        public HealthBar(String label, int current, int max, Color barColor) {
            this.label    = label;
            this.current  = current;
            this.max      = max;
            this.barColor = barColor;
            setOpaque(false);
            setPreferredSize(new Dimension(200, 30));
        }

        public void update(int current, int max) {
            this.current = current;
            this.max     = max;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int barH = 14;
            int barY = getHeight() / 2 - barH / 2 + 6;

            g2.setColor(new Color(30, 25, 45));
            g2.fillRoundRect(0, barY, getWidth(), barH, 6, 6);

            double pct   = max > 0 ? (double) current / max : 0;
            int    fillW = (int) (pct * getWidth());
            if (fillW > 0) {
                g2.setColor(barColor);
                g2.fillRoundRect(0, barY, fillW, barH, 6, 6);
            }

            g2.setColor(BORDER_GOLD);
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(0, barY, getWidth(), barH, 6, 6);

            g2.setFont(new Font("Serif", Font.BOLD, 11));
            g2.setColor(TEXT_MAIN);
            g2.drawString(label + ": " + current + "/" + max, 0, barY - 2);
            g2.dispose();
        }
    }

    public static JLabel makeLabel(String text, int style, int size, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Serif", style, size));
        lbl.setForeground(color);
        return lbl;
    }

    public static JPanel buildCard(String title, Color accentColor) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(BG_CARD);
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(accentColor.darker().darker());
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
            }
        };
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(10, 12, 10, 12));
        card.setMaximumSize(new Dimension(220, 200));

        JLabel lbl = makeLabel(title, Font.BOLD, 13, accentColor);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(lbl);
        card.add(Box.createRigidArea(new Dimension(0, 4)));
        return card;
    }
}
