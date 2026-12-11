package ie.atu.lab9;

public class Customer implements Printable{
    private String firstName;
    private String email;

    public Customer (String firstName, String email) {
        this.firstName = firstName;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "firstName='" + firstName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public String getDisplayText() {
        return firstName + " " + email;
    }
}
