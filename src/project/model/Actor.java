package project.model;

import java.util.Objects;

public class Actor extends Person {
    private final int height;

    public Actor(String name, String surname, Gender gender, int height) {
        super(name, surname, gender);
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return String.format("Актер %s %s (%d)", getName(), getSurname(),
                             getHeight());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null) {
            return false;
        }

        if (!(o instanceof Actor actor))
            return false;

        return getName().equals(actor.getName()) &&
               getSurname().equals(actor.getSurname()) &&
               getHeight() == actor.getHeight();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getSurname(), getHeight());
    }
}
