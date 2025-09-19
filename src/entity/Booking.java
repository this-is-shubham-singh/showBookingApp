package entity;

import java.util.List;

public class Booking {
    int booking_id;
    int user_id;
    int show_id;
    List<String> seats_booked;
    double total_amount;

    Booking(int booking_id, int user_id, int show_id, List<String> seats_Booked, double total_amount) {
        this.booking_id = booking_id;
        this.user_id = user_id;
        this.show_id = show_id;
        this.total_amount = total_amount;
    }
}
