import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ItemForm extends JFrame {
    private JTextField idField = new JTextField();
    private JTextField nameField = new JTextField();
    private JTextField placeField = new JTextField();
    private DatePicker datePicker = new DatePicker();
    private ButtonGroup group = new ButtonGroup();
    private DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Name", "Place", "Date", "Status"}, 0);
    private ArrayList<Item> items = DataStore.load("items.dat");

    public ItemForm() {
        super("Items");
        JPanel radios = new JPanel();
        for (ItemStatus st : ItemStatus.values()) {
            JRadioButton r = new JRadioButton(st.name(), st == ItemStatus.FOUND);
            r.setActionCommand(st.name());
            group.add(r);
            radios.add(r);
        }

        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.add(new JLabel("ID"));
        panel.add(idField);
        panel.add(new JLabel("Name"));
        panel.add(nameField);
        panel.add(new JLabel("Place"));
        panel.add(placeField);
        panel.add(new JLabel("Found Date"));
        panel.add(datePicker);
        panel.add(new JLabel("Status"));
        panel.add(radios);
        JButton addButton = new JButton("Add");
        panel.add(addButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        for (Item i : items) addRow(i);
        addButton.addActionListener(e -> addItem());

        setSize(600, 450);
        setLocationRelativeTo(null);
        Theme.apply(this);
    }

    private void addRow(Item i) {
        model.addRow(new Object[]{i.getId(), i.getName(), i.getPlace(),
                i.getFoundDate(), i.getStatus()});
    }

    private void addItem() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            for (Item i : items) {
                if (i.getId() == id) {
                    JOptionPane.showMessageDialog(this, "ID already exists");
                    return;
                }
            }
            ItemStatus status = ItemStatus.valueOf(
                    group.getSelection().getActionCommand());
            Item item = new Item(id, nameField.getText(),
                    placeField.getText(), datePicker.getDate(), status);
            items.add(item);
            DataStore.save("items.dat", items);
            addRow(item);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID must be a number");
        }
    }
}