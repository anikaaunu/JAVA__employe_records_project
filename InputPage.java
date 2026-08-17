
import javax.swing.*;
import java.awt.event.*;

public final class InputPage extends BasePage {
    private final JTextField idField;
    private final JTextField nameField;
    private final JTextField deptField;
    private final JButton addBtn;
    private final JButton showBtn;

    public InputPage() {
        super("Employee Management System", 400, 300);

        JLabel idLabel = new JLabel("ID:");
        idLabel.setBounds(30, 30, 100, 30);
        panel.add(idLabel);

        idField = new JTextField();
        idField.setBounds(140, 30, 200, 30);
        panel.add(idField);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 70, 100, 30);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(140, 70, 200, 30);
        panel.add(nameField);

        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setBounds(30, 110, 100, 30);
        panel.add(deptLabel);

        deptField = new JTextField();
        deptField.setBounds(140, 110, 200, 30);
        panel.add(deptField);

        addBtn = new JButton("Add");
        addBtn.setBounds(50, 170, 100, 40);
        addBtn.addActionListener(new AddAction(idField, nameField, deptField));
        panel.add(addBtn);

        showBtn = new JButton("Show Existing");
        showBtn.setBounds(180, 170, 150, 40);
        showBtn.addActionListener(new ShowAction(frame));
        panel.add(showBtn);
    }
}