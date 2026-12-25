import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ClaimForm extends JFrame {
    private ArrayList<Student> students = DataStore.load("students.dat");
    private ArrayList<Item> items = DataStore.load("items.dat");
    private ArrayList<Claim> claims = DataStore.load("claims.dat");
    private JTextField idField = new JTextField();
    private JComboBox<String> studentBox = new JComboBox<>();
    private JComboBox<String> itemBox = new JComboBox<>();
    private DatePicker datePicker = new DatePicker();
    private DefaultTableModel model = new DefaultTableModel(
            new String[]{"Claim ID", "Student", "Item", "Date"}, 0);

    public ClaimForm() {
        super("Claims");
        for (Student s : students) {
            studentBox.addItem(s.getId() + " - " + s.getName());
        }
        for (Item i : items) {
            if (i.getStatus() == ItemStatus.FOUND) {
                itemBox.addItem(i.getId() + " - " + i.getName());
            }
        }

        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.add(new JLabel("Claim ID"));
        panel.add(idField);
        panel.add(new JLabel("Student"));
        panel.add(studentBox);
        panel.add(new JLabel("Item"));
        panel.add(itemBox);
        panel.add(new JLabel("Claim Date"));
        panel.add(datePicker);
        JButton addButton = new JButton("Add");
        panel.add(addButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        for (Claim c : claims) addRow(c);
        addButton.addActionListener(e -> addClaim());

        setSize(600, 450);
        setLocationRelativeTo(null);
        Theme.apply(this);
    }

    private void addRow(Claim c) {
        String student = "" + c.getStudentId();
        for (Student s : students) {
            if (s.getId() == c.getStudentId()) student = s.getName();
        }
        String item = "" + c.getItemId();
        for (Item i : items) {
            if (i.getId() == c.getItemId()) item = i.getName();
        }
        model.addRow(new Object[]{c.getClaimId(), student, item,
                c.getClaimDate()});
    }

    private void addClaim() {
        if (studentBox.getSelectedItem() == null
                || itemBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Select student and item");
            return;
        }
        try {
            int id = Integer.parseInt(idField.getText().trim());
            for (Claim c : claims) {
                if (c.getClaimId() == id) {
                    JOptionPane.showMessageDialog(this, "ID already exists");
                    return;
                }
            }
            int studentId = students.get(studentBox.getSelectedIndex()).getId();
            int itemId = Integer.parseInt(
                    itemBox.getSelectedItem().toString().split(" - ")[0]);

            Claim claim = new Claim(id, studentId, itemId,
                    datePicker.getDate());
            claims.add(claim);
            DataStore.save("claims.dat", claims);

            for (int k = 0; k < items.size(); k++) {
                Item i = items.get(k);
                if (i.getId() == itemId) {
                    items.set(k, new Item(itemId, i.getName(), i.getPlace(),
                            i.getFoundDate(), ItemStatus.CLAIMED));
                }
            }
            DataStore.save("items.dat", items);
            addRow(claim);
            itemBox.removeItemAt(itemBox.getSelectedIndex());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID must be a number");
        }
    }
}