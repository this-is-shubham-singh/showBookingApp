package entity;

import java.sql.Date;

public class Show {
    int show_id;
    int movie_id;
    int theatre_id;
    Date timing;
    int available_seats;

    Show(int show_id, int movie_id, int theatre_id, Date timing, int available_seats) {
        this.show_id = show_id;
        this.movie_id = movie_id;
        this.theatre_id = theatre_id;
        this.timing = timing;
        this.available_seats = available_seats; 
    }
}
