package test;

import main.rules.FizzBuzzRule;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class FizzBuzzRuleTest {

    @ParameterizedTest
    @ValueSource(ints = {15, 30, 45, 60, 75, 90})
    void FizzBuzzForTest(int input) {
        FizzBuzzRule fizzBuzz = new FizzBuzzRule();

        String result = fizzBuzz.convert(input);

        assertEquals("FizzBuzz", result);
    }
}