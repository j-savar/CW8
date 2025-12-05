package ir.teaching.cw8.domain;

public class Address {
    private Integer id;
    private String city;
    private String postalCode;
    private String neighborhood;
    private User user;
    //private User user;


    public Address() {
    }

    public User getUser() {
        return user;
    }

    public Address(String city, String postalCode, String neighborhood , User user) {
        this.city = city;
        this.postalCode = postalCode;
        this.neighborhood = neighborhood;
        this.user = user;
    }

    public Address(Integer id, String city, String postalCode, String neighborhood, User user) {
        this.id = id;
        this.city = city;
        this.postalCode = postalCode;
        this.neighborhood = neighborhood;
        this.user = user;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    @Override
    public String toString() {
        return "Address{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", postalCode='" + postalCode + '\'' +
                ", neighborhood='" + neighborhood + '\'' +
                ", user=" + user +
                '}';
    }
}
