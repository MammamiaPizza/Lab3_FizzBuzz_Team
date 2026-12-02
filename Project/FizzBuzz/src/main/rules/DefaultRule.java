package main.rules;

public class DefaultRule implements Rule {
    @Override
    public boolean matches(int number) {
        return true;
    }

    @Override
    public String apply(int number) {
        return String.valueOf(number);
    }
}
