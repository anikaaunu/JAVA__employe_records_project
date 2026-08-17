import javax.swing.*;

public abstract class BasePage {
    protected final JFrame frame;
    protected final JPanel panel;

    public BasePage(String title, int width, int height) {
        frame = new JFrame(title);
        frame.setSize(width, height);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setLayout(null);
        frame.add(panel);
    }

    public JFrame getFrame() {
        return frame;
    }
}