import java.awt.Font;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Campus Lost & Found");
        JMenuBar bar = new JMenuBar();
        JMenu menu = new JMenu("Forms");

        JMenuItem studentItem = new JMenuItem("Students");
        studentItem.addActionListener(e -> new StudentForm().setVisible(true));
        menu.add(studentItem);

        JMenuItem itemItem = new JMenuItem("Items");
        itemItem.addActionListener(e -> new ItemForm().setVisible(true));
        menu.add(itemItem);

        JMenuItem claimItem = new JMenuItem("Claims");
        claimItem.addActionListener(e -> new ClaimForm().setVisible(true));
        menu.add(claimItem);

        bar.add(menu);
        frame.setJMenuBar(bar);

        JLabel title = new JLabel("Campus Lost & Found", JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 30));
        frame.add(title);
        Theme.apply(frame);

        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}