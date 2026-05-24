import javax.swing.*;
import java.awt.*;


public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {}

            JFrame frame = new JFrame(" RPG de Mordor — El Señor de los Anillos");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1100, 720);
            frame.setMinimumSize(new Dimension(900, 600));
            frame.setLocationRelativeTo(null);

            CardLayout cardLayout = new CardLayout();
            JPanel cardPanel = new JPanel(cardLayout);
            cardPanel.setBackground(UIComponents.BG_DARK);

            cardPanel.add(new MenuScreen(frame, cardPanel, cardLayout).build(), "menu");

            frame.setContentPane(cardPanel);
            frame.setVisible(true);
        });
    }
}
