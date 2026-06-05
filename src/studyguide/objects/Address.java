package studyguide.objects;

import java.io.Serializable;
import java.util.Objects;

/** Address is a mutable class used to demonstrate composition and cloning. */
public class Address implements Cloneable, Serializable {
    private static final long serialVersionUID = 1L;

    private String city;
    private String street;

    /** Default constructor sets safe initial values. */
    public Address() {
        this("unknown", "unknown");
    }

    /** Constructor with parameters initializes a complete object. */
    public Address(String city, String street) {
        this.city = city;
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    @Override
    public Address clone() throws CloneNotSupportedException {
        return (Address) super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Address)) {
            return false;
        }
        Address other = (Address) obj;
        return Objects.equals(city, other.city) && Objects.equals(street, other.street);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, street);
    }

    @Override
    public String toString() {
        return city + ", " + street;
    }
}

