package main;

import java.util.List;
import main.rules.BuzzRule;
import main.rules.DefaultRule;
import main.rules.FizzBuzzRule;
import main.rules.FizzRule;

public class MainProgram {

	public static void main(String[] args) {
		FizzBuzz fizzBuzz = new FizzBuzz(List.of(
				new FizzBuzzRule(), new FizzRule(), new BuzzRule(), new DefaultRule()));
		for (int number = 1; number <= 100; number++) {
			System.out.println(fizzBuzz.convert(number));
		}
	}

}
