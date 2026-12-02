package main.rules;

public class DefaultRule implements Rule {
    @Override
    public boolean matches(int number) {
        return false;
    }

    @Override
    public String apply(int number) {
        return null;
    }
}
