package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.rules.BuzzRule;
import main.rules.Rule;

class BuzzTest {

	private static final int[] ALL_BUZZ_NUMBERS_IN_RANGE = {
		5, 10, 15, 20, 25, 30, 35, 40, 45, 50,
		55, 60, 65, 70, 75, 80, 85, 90, 95, 100
	};

	private Rule buzzRule;

	@BeforeEach
	void setUp() {
		buzzRule = new BuzzRule();
	}

	@Test
	@DisplayName("matches() should return true for ALL multiples of 5 in 1-100 (including 15, 30, ...)")
	void shouldMatchAllMultiplesOfFiveInRange() {
		for (int number : ALL_BUZZ_NUMBERS_IN_RANGE) {
			assertTrue(buzzRule.matches(number), "Expected matches(" + number + ") to be true");
		}
	}

	@Test
	@DisplayName("matches() should return false for ALL non-multiples of 5 in 1-100")
	void shouldNotMatchAnyNonMultipleOfFiveInRange() {
		for (int base = 0; base < 100; base += 5) {
			assertFalse(buzzRule.matches(base + 1), "Expected matches(" + (base + 1) + ") to be false");
			assertFalse(buzzRule.matches(base + 2), "Expected matches(" + (base + 2) + ") to be false");
			assertFalse(buzzRule.matches(base + 3), "Expected matches(" + (base + 3) + ") to be false");
			assertFalse(buzzRule.matches(base + 4), "Expected matches(" + (base + 4) + ") to be false");
		}
	}

	@Test
	@DisplayName("matches() should return false for numbers outside 1 <= number <= 100")
	void shouldNotMatchNumbersOutsideRange() {
		int[] outOfRange = {
			Integer.MIN_VALUE, -100, -15, -10, -5, -1, 0, 101, 105, 110, 115, 500, Integer.MAX_VALUE
		};
		for (int number : outOfRange) {
			assertFalse(buzzRule.matches(number), "Expected matches(" + number + ") to be false");
		}
	}

	@Test
	@DisplayName("apply() should return 'Buzz' for ALL multiples of 5 in 1-100")
	void shouldReturnBuzzForAllMultiplesOfFiveInRange() {
		for (int number : ALL_BUZZ_NUMBERS_IN_RANGE) {
			assertEquals("Buzz", buzzRule.apply(number), "Expected apply(" + number + ") to return 'Buzz'");
		}
	}
}
