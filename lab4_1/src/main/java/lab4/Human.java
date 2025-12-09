package lab4;

import java.io.Serializable;

public class Human implements Serializable {
    private String name;

    public Human(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + name;
    }
}

class OrdinaryPassenger extends Human {
    public OrdinaryPassenger(String name) {
        super(name);
    }
}

class Firefighter extends Human {
    public Firefighter(String name) {
        super(name);
    }
}

class Policeman extends Human {
    public Policeman(String name) {
        super(name);
    }
}
