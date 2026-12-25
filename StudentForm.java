import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentForm extends JFrame {
    private JTextField idField = new JTextField();
    private JTextField nameField = new JTextField();
    private JTextField phoneField = new JTextField();
    private JTextField deptField = new JTextField();
    private DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Name", "Phone", "Department"}, 0);
    private ArrayList<Student> students = DataStore.load("students.dat");

    public StudentForm() {
        super("Students");
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.add(new JLabel("ID"));
        panel.add(idField);
        panel.add(new JLabel("Name"));
        panel.add(nameField);
        panel.add(new JLabel("Phone"));
        panel.add(phoneField);
        panel.add(new JLabel("Department"));
        panel.add(deptField);
        JButton addButton = new JButton("Add");
        panel.add(addButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        for (Student s : students) addRow(s);
        addButton.addActionListener(e -> addStudent());

        setSize(500, 400);
        setLocationRelativeTo(null);
        Theme.apply(this);
    }

    private void addRow(Student s) {
        model.addRow(new Object[]{s.getId(), s.getName(),
                s.getPhone(), s.getDepartment()});
    }

    private void addStudent() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            for (Student s : students) {
                if (s.getId() == id) {
                    JOptionPane.showMessageDialog(this, "ID already exists");
                    return;
                }
            }
            Student s = new Student(id, nameField.getText(),
                    phoneField.getText(), deptField.getText());
            students.add(s);
            DataStore.save("students.dat", students);
            addRow(s);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID must be a number");
        }
    }
}