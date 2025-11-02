/* SwingCRUD.java
 * Minimal Swing frame as a placeholder for CRUD GUI.
 */
import javax.swing.*;

public class SwingCRUD {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("CRUD Demo");
            frame.setSize(500, 200);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel panel = new JPanel();
            panel.add(new JLabel("Placeholder GUI - implement fields and buttons as needed."));
            frame.add(panel);
            frame.setVisible(true);
        });
    }
}
