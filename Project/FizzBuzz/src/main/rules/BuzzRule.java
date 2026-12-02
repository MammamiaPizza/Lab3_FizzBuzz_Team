package main.rules;

public class BuzzRule implements Rule {

	@Override
	public boolean matches(int number) {
		if (number < 1 || number > 100) {
			return false;
		}
		if (number % 5 == 0) {
			return true;
		}
		return false;
	}

	@Override
	public String apply(int number) {
		return "Buzz";
	}
}
