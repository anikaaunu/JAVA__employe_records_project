import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public final class AddAction implements ActionListener {
    private final JTextField idField;
    private final JTextField nameField;
    private final JTextField deptField;

    public AddAction(JTextField idField, JTextField nameField, JTextField deptField) {
        this.idField = idField;
        this.nameField = nameField;
        this.deptField = deptField;
    }


    public void actionPerformed(ActionEvent ae) {
        String id = idField.getText();
        String name = nameField.getText();
        String dept = deptField.getText();

        if (!id.isEmpty() && !name.isEmpty() && !dept.isEmpty()) {
            try (FileWriter fw = new FileWriter(Constants.FILE_NAME, true)) {
                fw.write(id + "," + name + "," + dept + "\n");
                idField.setText("");
                nameField.setText("");
                deptField.setText("");
                JOptionPane.showMessageDialog(null, "Employee added successfully.");
            } catch (IOException ioe) {
                JOptionPane.showMessageDialog(null, "Error writing to file.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Please fill in all fields.");
        }
    }
}