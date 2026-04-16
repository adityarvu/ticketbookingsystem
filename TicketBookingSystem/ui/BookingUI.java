package ui;

import javax.swing.*;
import java.awt.*;
import models.User;
import services.BookingService;

public class BookingUI {

    public static void show(User user, String movieName) {

        JFrame frame = new JFrame("🎟️ Book Ticket");
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("🎬 " + movieName, SwingConstants.CENTER);

        JComboBox<String> seats = new JComboBox<>();
        for (char r = 'A'; r <= 'F'; r++) {
            for (int i = 1; i <= 10; i++) {
                seats.addItem(r + "" + i);
            }
        }

        JButton book = new JButton("Confirm Booking");

        BookingService service = new BookingService();

        book.addActionListener(e -> {
            String seat = (String) seats.getSelectedItem();

            service.book(user.getUsername(), movieName, seat);

            JOptionPane.showMessageDialog(frame,
                    "Booked!\n" + movieName + "\nSeat: " + seat);

            frame.dispose();
            DashboardUI.show(user);
        });

        panel.add(title);
        panel.add(new JLabel("Select Seat:"));
        panel.add(seats);
        panel.add(book);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}