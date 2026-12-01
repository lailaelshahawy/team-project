package app;
import javax.swing.*;

/**
 * Launches the Memory Game application demo.
 */
public class MemoryGameDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MemoryGameBuilder builder = new MemoryGameBuilder();
            JFrame application = builder.build();
            application.setVisible(true);
        });
    }
}