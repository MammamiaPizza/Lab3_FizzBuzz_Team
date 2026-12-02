package test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

import main.rules.DefaultRule;
import main.rules.Rule;

class DefaultRuleTest {

    private final Rule rule = new DefaultRule();

    @ParameterizedTest
    @MethodSource("numbers")
    void shouldMatchAnyNumber(int number) {
        assertTrue(rule.matches(number));
    }

    @ParameterizedTest
    @MethodSource("numbers")
    void shouldReturnOriginalNumber(int number) {
        assertEquals(Integer.toString(number), rule.apply(number));
    }

    static IntStream numbers() {
        return IntStream.rangeClosed(1, 100);
    }
}
