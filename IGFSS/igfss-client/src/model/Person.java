package model;
import java.io.Serializable;

public class Person implements Serializable {
    private String fullName;
    private String phone;
    private String email;

    public Person(String fullName, String phone, String email) {
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
    }

    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return fullName + " | Phone: " + phone + " | Email: " + email;
    }
}
