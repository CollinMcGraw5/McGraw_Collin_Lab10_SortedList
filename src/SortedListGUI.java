import javax.swing.*;
import java.awt.*;

public class SortedListGUI extends JFrame {
    private SortedList sortedList = new SortedList();
    private JTextArea displayArea = new JTextArea(10, 30);
    private JTextField inputField = new JTextField(20);
    private JButton addButton = new JButton("Add");
    private JButton searchButton = new JButton("Search");

    public SortedListGUI() {
        setTitle("SortedList GUI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        add(new JLabel("Enter String:"));
        add(inputField);
        add(addButton);
        add(searchButton);
        add(scrollPane);

        addButton.addActionListener(e -> {
            String text = inputField.getText().trim();
            if (!text.isEmpty()) {
                sortedList.add(text);
                updateDisplay("Added: " + text);
            }
        });

        searchButton.addActionListener(e -> {
            String text = inputField.getText().trim();
            if (!text.isEmpty()) {
                int result = sortedList.search(text);
                if (result >= 0) {
                    updateDisplay("Found '" + text + "' at index " + result);
                } else {
                    updateDisplay("'" + text + "' not found. Would be at index " + (-result - 1));
                }
            }
        });

        pack();
        setVisible(true);
    }

    private void updateDisplay(String message) {
        displayArea.setText("");
        displayArea.append(message + "\n");
        displayArea.append("Current List:\n");
        for (String s : sortedList.getList()) {
            displayArea.append(s + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SortedListGUI::new);
    }
}
