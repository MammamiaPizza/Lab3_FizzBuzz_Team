package test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import main.MainProgram;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {
    @Test
    void shouldPrintResultsFromOneToOneHundred() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(output)) {
            System.setOut(captured);
            MainProgram.main(new String[0]);
        } finally {
            System.setOut(original);
        }

        String[] lines = output.toString().lines().toArray(String[]::new);
        assertEquals(100, lines.length);
        for (int number = 1; number <= 100; number++) {
            String expected = number % 15 == 0 ? "FizzBuzz"
                    : number % 3 == 0 ? "Fizz"
                    : number % 5 == 0 ? "Buzz" : Integer.toString(number);
            assertEquals(expected, lines[number - 1], "number " + number);
        }
    }
}
