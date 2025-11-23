package org.example;

public class Puppy implements Cutie {

    @Override
    public String description() {
        return "A playful puppy with big floppy ears.";
    }

    @Override
    public Integer cutenessRating() {
        return 10;
    }

    @Override
    public String toString() {
        return "Puppy{" +
                "description='" + description() + '\'' +
                ", cutenessRating=" + cutenessRating() +
                '}';
    }
}
