package studyguide.objects;

import java.io.Serializable;
import java.util.Objects;

/** Cloneable is a marker interface; it has no methods but allows Object.clone(). */
public class Person implements Cloneable, Comparable<Person>, Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private Address address; // Composition: Person HAS-A Address.

    /** Default constructor sets safe initial values. */
    public Person() {
        this(0, "unknown", new Address());
    }

    /** Constructor with parameters initializes a complete object. */
    public Person(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Accessor methods hide fields and control access.
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    /** compareTo decides the natural order used by Collections.sort(). */
    @Override
    public int compareTo(Person other) {
        return Integer.compare(this.id, other.id);
    }

    /**
     * Deep clone: clone the nested Address too.
     * Shallow clone would copy the Address reference only.
     */
    @Override
    public Person clone() throws CloneNotSupportedException {
        Person cloned = (Person) super.clone();
        cloned.address = this.address.clone();
        return cloned;
    }

    /**
     * This method intentionally performs a shallow clone for study purposes.
     * It copies id/name/address fields, but address remains the same object reference.
     */
    public Person shallowCloneForStudy() throws CloneNotSupportedException {
        return (Person) super.clone();
    }

    /** equals checks logical equality, not memory address identity. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Person)) {
            return false;
        }
        Person other = (Person) obj;
        return id == other.id
                && Objects.equals(name, other.name)
                && Objects.equals(address, other.address);
    }

    /** Equal objects must return equal hash codes for HashMap/HashSet. */
    @Override
    public int hashCode() {
        return Objects.hash(id, name, address);
    }

    /** toString gives readable debugging output. */
    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "', address=" + address + "}";
    }
}

