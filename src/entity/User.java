package entity;

public class User {
    int user_id;
    String name;
    String email;
    String phone;

    User(int user_id, String name, String email, String phone) {
        this.user_id = user_id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}
