package main;

import main.rules.Rule;
import java.util.List;

public class FizzBuzz {

    private final List<Rule> rules;

    public FizzBuzz(List<Rule> rules) {
        this.rules = rules;
    }

    public String convert(int number) {
        for (Rule rule : rules) {
            if (rule.matches(number)) {
                return rule.apply(number);
            }
        }

        throw new IllegalStateException("No matching rule found for number: " + number);
    }
}
