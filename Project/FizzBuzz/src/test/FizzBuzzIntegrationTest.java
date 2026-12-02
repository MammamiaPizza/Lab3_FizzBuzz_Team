package test;

import java.util.List;
import main.FizzBuzz;
import main.rules.BuzzRule;
import main.rules.DefaultRule;
import main.rules.FizzBuzzRule;
import main.rules.FizzRule;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzIntegrationTest {
    private final FizzBuzz fizzBuzz = new FizzBuzz(List.of(
            new FizzBuzzRule(), new FizzRule(), new BuzzRule(), new DefaultRule()));

    @ParameterizedTest
    @CsvSource({"1, 1", "2, 2", "3, Fizz", "4, 4", "5, Buzz", "6, Fizz",
            "7, 7", "10, Buzz", "15, FizzBuzz", "30, FizzBuzz", "90, FizzBuzz",
            "98, 98", "99, Fizz", "100, Buzz"})
    void shouldReturnCorrectResult(int number, String expected) {
        assertEquals(expected, fizzBuzz.convert(number));
    }
}
