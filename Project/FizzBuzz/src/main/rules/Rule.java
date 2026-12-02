package main.rules;

public interface Rule {
    boolean matches(int number);

    String apply(int number);
}