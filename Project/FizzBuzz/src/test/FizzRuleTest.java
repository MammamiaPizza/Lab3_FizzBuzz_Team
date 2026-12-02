package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import main.rules.FizzRule;
import main.rules.Rule;

class FizzRuleTest {

	//Config
	Rule testingRule = new FizzRule();


	@Test
	void TC01() {
		assertEquals("Fizz",testingRule.apply(51));
	}

	@Test
	void TC02() {
		assertEquals("Fizz",testingRule.apply(99));
	}

	@Test
	void TC03() {
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,() -> testingRule.apply(-3));
		assertEquals("Out of Range", exception.getMessage());
	}

	@Test
	void TC04() {
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,() -> testingRule.apply(120));
		assertEquals("Out of Range", exception.getMessage());
	}

}
