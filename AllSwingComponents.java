import javax.swing.*;
import java.awt.*;

public class AllSwingComponents {
    public static void main(String[] args) {

        JFrame frame = new JFrame("All Swing Components");
        frame.setSize(600, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // 1. JLabel
        JLabel label = new JLabel("Enter your name:");
        frame.add(label);

        // 2. JTextField
        JTextField textField = new JTextField(15);
        frame.add(textField);

        // 3. JPasswordField
        JPasswordField passwordField = new JPasswordField(15);
        passwordField.setToolTipText("Enter password");
        frame.add(passwordField);

        // 4. JButton
        JButton button = new JButton("Submit");
        frame.add(button);

        // 5. JCheckBox
        JCheckBox checkBox = new JCheckBox("I like Java");
        frame.add(checkBox);

        // 6. JRadioButton
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);

        frame.add(male);
        frame.add(female);

        // 7. JComboBox
        String[] courses = {"Java", "Python", "C++"};
        JComboBox<String> comboBox = new JComboBox<>(courses);
        frame.add(comboBox);

        // 8. JList
        String[] subjects = {"DBMS", "OS", "CN", "OOP"};
        JList<String> list = new JList<>(subjects);
        list.setVisibleRowCount(3);
        frame.add(new JScrollPane(list));

        // 9. JTextArea
        JTextArea textArea = new JTextArea(3, 20);
        textArea.setText("Write your comments here");
        frame.add(new JScrollPane(textArea));

        // 10. JTable
        String[][] data = {
            {"101", "Rahul"},
            {"102", "Priya"}
        };

        String[] columns = {"ID", "Name"};
        JTable table = new JTable(data, columns);
        frame.add(new JScrollPane(table));

        // 11. JSlider
        JSlider slider = new JSlider(0, 100, 50);
        slider.setMajorTickSpacing(25);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        frame.add(slider);

        // 12. JProgressBar
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(60);
        progressBar.setStringPainted(true);
        frame.add(progressBar);

        // 13. JMenuBar, JMenu, JMenuItem
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");

        exit.addActionListener(e -> frame.dispose());

        menu.add(exit);
        menuBar.add(menu);
        frame.setJMenuBar(menuBar);

        // 14. Button event and JOptionPane
        button.addActionListener(e -> {
            String name = textField.getText();

            JOptionPane.showMessageDialog(
                frame,
                "Hello, " + name
                + "\nCourse: " + comboBox.getSelectedItem()
                + "\nJava selected: " + checkBox.isSelected()
            );
        });

        // 15. Display the window
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
