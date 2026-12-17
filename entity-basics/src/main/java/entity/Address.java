package entity;


import jakarta.persistence.Embeddable;

@Embeddable
public class Address {
    private String dist;
    private String state;

    public Address() {
    }

    public Address(String dist, String state) {
        this.dist = dist;
        this.state = state;
    }

    public String getDist() {
        return dist;
    }

    public void setDist(String dist) {
        this.dist = dist;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Address{dist='" + dist + "', state='" + state + "'}";
    }
}
