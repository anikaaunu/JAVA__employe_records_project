import javax.swing.*;
import java.awt.event.*;

public final class BackAction implements ActionListener {
    private final JFrame currentFrame;

    public BackAction(JFrame currentFrame) {
        this.currentFrame = currentFrame;
    }


    public void actionPerformed(ActionEvent ae) {
        currentFrame.dispose();
        new InputPage().getFrame().setVisible(true);
    }
}