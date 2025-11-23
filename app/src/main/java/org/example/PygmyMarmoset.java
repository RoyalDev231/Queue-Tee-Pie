package org.example;

public class PygmyMarmoset implements Cutie {

    @Override
    public String description() {
        return "A pygmy marmoset with big curious eyes.";
    }

    @Override
    public Integer cutenessRating() {
        return 8;
    }

    @Override
    public String toString() {
        return "PygmyMarmoset{" +
                "description='" + description() + '\'' +
                ", cutenessRating=" + cutenessRating() +
                '}';
    }
}
