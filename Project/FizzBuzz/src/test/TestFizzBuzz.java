package test;

import main.rules.FizzBuzz;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TestFizzBuzz {

    @ParameterizedTest
    @ValueSource(ints = {15, 30, 45, 60})
    void shouldReturnFizzBuzzForMultiplesOf15(int input) {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String result = fizzBuzz.convert(input);

        assertEquals("FizzBuzz", result);
    }
}