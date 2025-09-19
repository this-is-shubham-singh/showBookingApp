package entity;

public class Seat {
    int seat_id;
    int show_id;
    String seat_number;
    Boolean is_booked;

    Seat(int seat_id, int show_id, String seat_number) {
        this.seat_id = seat_id;
        this.show_id = show_id;
        this.seat_number = seat_number;
        this.is_booked = false;
    }
}
