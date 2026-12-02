package Project.FizzBuzz.src.main;

public interface Rule {
    boolean matches(int number);

    String apply(int number);
}