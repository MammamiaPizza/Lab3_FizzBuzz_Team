package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import main.rules.DefaultRule;
import main.rules.Rule;

class DefaultRuleTest {

    private final Rule rule = new DefaultRule();

    @Test
    void shouldMatchAnyNumber() {
        assertTrue(rule.matches(1));
        assertTrue(rule.matches(3));
        assertTrue(rule.matches(5));
        assertTrue(rule.matches(15));
    }

    @Test
    void shouldReturnOriginalNumber() {
        assertEquals("1", rule.apply(1));
        assertEquals("2", rule.apply(2));
        assertEquals("4", rule.apply(4));
        assertEquals("7", rule.apply(7));
        assertEquals("98", rule.apply(98));
    }
}
