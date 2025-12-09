package lab4.humans;

import java.io.Serializable;

public abstract class Human implements Serializable {
    private final String role;

    protected Human(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return role;
    }
}
