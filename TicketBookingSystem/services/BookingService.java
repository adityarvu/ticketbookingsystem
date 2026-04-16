package services;

import models.Ticket;
import utils.FileHandler;

import java.util.*;

public class BookingService {

    private final String FILE = "data/bookings.txt";

    // 🔥 BOOK TICKET (MOVIE NAME + SEAT)
    public void book(String username, String movieName, String seat) {

        if (username == null || movieName == null || seat == null) {
            return;
        }

        List<String> bookings = FileHandler.read(FILE);

        String newBooking = username + "|" + movieName + "|" + seat;

        // ❌ Prevent duplicate booking
        if (bookings.contains(newBooking)) {
            return;
        }

        FileHandler.write(FILE, newBooking);
    }

    // 🔥 CANCEL BOOKING
    public void cancel(String username, String movieName, String seat) {

        List<String> bookings = FileHandler.read(FILE);
        List<String> updated = new ArrayList<>();

        String target = username + "|" + movieName + "|" + seat;

        for (String b : bookings) {
            if (!b.equals(target)) {
                updated.add(b);
            }
        }

        // ✅ Safe overwrite
        FileHandler.overwrite(FILE, updated);
    }

    // 🔥 GET USER HISTORY
    public String getHistory(String username) {

        StringBuilder sb = new StringBuilder();
        List<String> bookings = FileHandler.read(FILE);

        for (String b : bookings) {

            String[] data = b.split("\\|");

            if (data.length == 3 && data[0].equals(username)) {

                sb.append("🎬 ").append(data[1])
                  .append(" | Seat: ").append(data[2])
                  .append("\n");
            }
        }

        if (sb.length() == 0) {
            return "No bookings found.";
        }

        return sb.toString();
    }
}