package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import main.FizzBuzz;
import main.rules.DefaultRule;
import main.rules.Rule;

import java.util.List;

public class FizzBuzzTest {

    @Test
    void shouldReturnDefaultValue() {
        FizzBuzz fizzBuzz = new FizzBuzz(
                List.of(new DefaultRule()));

        assertEquals("7", fizzBuzz.convert(7));
    }

    @Test
    void houldReturnFirstMatchingRule() {

        Rule customRule = new Rule() {
            public boolean matches(int number) {
                return number % 7 == 0;
            }

            public String apply(int number) {
                return "Custom";
            }
        };

        FizzBuzz fizzBuzz = new FizzBuzz(List.of(customRule, new DefaultRule()));

        assertEquals("Custom", fizzBuzz.convert(7));
        assertEquals("8", fizzBuzz.convert(8));
    }

    @Test
    void shouldThrowWhenNoRulesMatch() {
        FizzBuzz fizzBuzz = new FizzBuzz(List.of());

        assertThrows(
                IllegalStateException.class,
                () -> fizzBuzz.convert(7));
    }
}
