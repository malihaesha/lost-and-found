import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import javax.swing.*;

public class DatePicker extends JButton {
    private LocalDate selected = LocalDate.now();
    private YearMonth month;

    public DatePicker() {
        setText(getDate().toString());
        addActionListener(e -> showCalendar());
    }

    public Date getDate() {
        return new Date(selected.getDayOfMonth(),
                selected.getMonthValue(), selected.getYear());
    }

    private void showCalendar() {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this),
                "Select Date", Dialog.ModalityType.APPLICATION_MODAL);
        month = YearMonth.from(selected);
        draw(dialog);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void draw(JDialog dialog) {
        JButton prev = new JButton("<");
        JButton next = new JButton(">");
        prev.addActionListener(e -> {
            month = month.minusMonths(1);
            draw(dialog);
        });
        next.addActionListener(e -> {
            month = month.plusMonths(1);
            draw(dialog);
        });

        JPanel top = new JPanel();
        top.add(prev);
        top.add(new JLabel(month.getMonth() + " " + month.getYear()));
        top.add(next);

        JPanel grid = new JPanel(new GridLayout(0, 7));
        for (String d : new String[]{"Su", "Mo", "Tu", "We", "Th", "Fr", "Sa"}) {
            grid.add(new JLabel(d, SwingConstants.CENTER));
        }
        int blanks = month.atDay(1).getDayOfWeek().getValue() % 7;
        for (int k = 0; k < blanks; k++) grid.add(new JLabel());

        for (int d = 1; d <= month.lengthOfMonth(); d++) {
            LocalDate date = month.atDay(d);
            JButton b = new JButton("" + d);
            b.setMargin(new Insets(2, 2, 2, 2));
            b.addActionListener(e -> {
                selected = date;
                setText(getDate().toString());
                dialog.dispose();
            });
            grid.add(b);
        }

        dialog.getContentPane().removeAll();
        dialog.add(top, BorderLayout.NORTH);
        dialog.add(grid, BorderLayout.CENTER);
        dialog.revalidate();
        dialog.repaint();
    }
}
