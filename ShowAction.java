
import javax.swing.*;
import java.awt.event.*;

public final class ShowAction implements ActionListener {
    private final JFrame currentFrame;

    public ShowAction(JFrame currentFrame) {
        this.currentFrame = currentFrame;
    }


    public void actionPerformed(ActionEvent ae) {
        currentFrame.dispose();
        new ShowPage().getFrame().setVisible(true);
    }
}
