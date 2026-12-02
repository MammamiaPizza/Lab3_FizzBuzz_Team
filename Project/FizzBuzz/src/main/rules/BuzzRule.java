package main.rules;

public class BuzzRule implements Rule {

	@Override
	public boolean matches(int number) {
		return false;
	}

	@Override
	public String apply(int number) {
		return "";
	}
}
