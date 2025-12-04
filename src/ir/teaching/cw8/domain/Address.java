package ir.teaching.cw8.domain;

public class Address {
    private Integer id;
    private String city;
    private String postalCode;
    private String neighborhood;
    //private User user;


    public Address() {
    }

    public Address(String city, String postalCode, String neighborhood) {
        this.city = city;
        this.postalCode = postalCode;
        this.neighborhood = neighborhood;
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
}
