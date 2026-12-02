package main.rules;

public class FizzBuzzRule implements Rule {

    @Override
    public boolean matches(int number) {
        return number % 15 == 0;
    }

    @Override
    public String apply(int number) {
        return convert(number);
    }

    public String convert(int number) {
        if (matches(number)) {
            return "FizzBuzz";
        }else
            return String.valueOf(number);
    }
    
}
