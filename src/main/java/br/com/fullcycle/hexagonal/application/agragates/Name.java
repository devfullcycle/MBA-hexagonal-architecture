package br.com.fullcycle.hexagonal.application.agragates;

public record Name(String value) {

    public Name {
        if (value == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }
    }
}
