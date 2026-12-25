import java.awt.*;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;

public class Theme {
    static final Color DARK = new Color(0, 105, 112);
    static final Color LIGHT = new Color(232, 246, 246);
    static final Color ACCENT = new Color(255, 111, 89);

    public static void apply(JFrame f) {
        style(f.getContentPane());
        JMenuBar bar = f.getJMenuBar();
        if (bar != null) {
            bar.setOpaque(true);
            bar.setBackground(DARK);
            for (int i = 0; i < bar.getMenuCount(); i++) {
                bar.getMenu(i).setForeground(Color.WHITE);
            }
        }
    }

    private static void style(Component c) {
        if (c instanceof JButton) {
            JButton b = (JButton) c;
            b.setUI(new BasicButtonUI());
            b.setBackground(ACCENT);
            b.setForeground(Color.WHITE);
            return;
        }
        if (c instanceof JTable) {
            JTable t = (JTable) c;
            t.setRowHeight(26);
            t.setSelectionBackground(ACCENT);
            DefaultTableCellRenderer head = new DefaultTableCellRenderer();
            head.setBackground(DARK);
            head.setForeground(Color.WHITE);
            head.setHorizontalAlignment(SwingConstants.CENTER);
            t.getTableHeader().setDefaultRenderer(head);
            return;
        }
        if (c instanceof JComboBox) return;
        if (c instanceof JPanel || c instanceof JRadioButton
                || c instanceof JViewport) {
            c.setBackground(LIGHT);
        }
        if (c instanceof JLabel) c.setForeground(DARK);
        if (c instanceof Container) {
            for (Component child : ((Container) c).getComponents()) {
                style(child);
            }
        }
    }
}
