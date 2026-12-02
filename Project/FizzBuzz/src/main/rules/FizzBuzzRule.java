package main.rules;

public class FizzBuzzRule {

    public String convert(int number) {
        if (number % 15 == 0) {
            return "FizzBuzz";
        }else
            return String.valueOf(number);
    }
    
}