package ir.teaching.cw8.DTO;

public class UserRegistrationDto {
    private String firstName;
    private String lastName;
    private String city;
    private String neighborhood;

    public UserRegistrationDto(String firstName, String lastName, String city, String neighborhood) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.city = city;
        this.neighborhood = neighborhood;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    @Override
    public String toString() {
        return "UserRegistrationDto{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", city='" + city + '\'' +
                ", neighborhood='" + neighborhood + '\'' +
                '}';
    }
}
