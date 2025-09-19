package entity;

public class Movie {
    int movie_id;
    String title;
    String genre;
    String language;
    int duration;

    Movie(int movie_id, String title, String genre, String language, int duration) {
        this.movie_id = movie_id;
        this.title = title;
        this.genre = genre;
        this.language = language;
        this.duration = duration;
    }
}