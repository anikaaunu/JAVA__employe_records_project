import javax.swing.*;
import java.io.*;

public final class ShowPage extends BasePage {
    private final JTextArea textArea;

    public ShowPage() {
        super("Employee Records", 500, 400);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setBounds(30, 30, 420, 250);
        panel.add(scroll);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(180, 300, 100, 40);
        backBtn.addActionListener(new BackAction(frame));
        panel.add(backBtn);

        loadEmployees();
    }

    private void loadEmployees() {
        File file = new File(Constants.FILE_NAME);
        if (!file.exists()) {
            textArea.setText("No employee records found.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            StringBuilder allData = new StringBuilder("ID\tName\tDepartment\n");
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    allData.append(parts[0]).append("\t").append(parts[1]).append("\t").append(parts[2]).append("\n");
                }
            }
            textArea.setText(allData.toString());
        } catch (IOException ioe) {
            textArea.setText("Error reading the file.");
        }
    }
}

