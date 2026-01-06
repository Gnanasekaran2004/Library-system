package models;

public class Member extends Person {
    private static final long serialVersionUID = 1L;
    private String email;
    private String phone;

    public Member(String id, String name, String email, String phone) {
        super(id, name);
        this.email = email;
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return super.toString() + ", Email: " + email + ", Phone: " + phone;
    }
}
