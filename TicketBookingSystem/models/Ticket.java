package models;

public class Ticket {
    protected int id;
    protected String name;
    protected double price;
    protected int seats;

    public Ticket(int id, String name, double price, int seats) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.seats = seats;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getSeats() { return seats; }

    public void bookSeat() {
        if (seats > 0) seats--;
    }

    // ✅ ADD THIS (IMPORTANT)
    public void cancelSeat() {
        seats++;
    }
}