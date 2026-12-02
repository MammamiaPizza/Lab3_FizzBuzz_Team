package main.rules;

public class FizzRule implements Rule  {
    public boolean matches(int number){
        if ((number > 100) || (number < 1)) {
            throw new IllegalArgumentException("Out of Range");
        }
        if (number % 3 == 0){
            return true;
        }
        return false;
    }

    public String apply(int number){
        if (matches(number)){
            return "Fizz";
        }
        return String.valueOf(number); 
    }
}