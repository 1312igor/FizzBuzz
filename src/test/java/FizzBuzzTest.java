import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest {
    @Test
    public void poinnoZwrocic1() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String wynik = fizzBuzz.gra(1);
        Assertions.assertEquals("1", wynik);
    }

    @Test
    public void poinnoZwrocicliczbe() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String wynik = fizzBuzz.gra(2);
        Assertions.assertEquals("2", wynik);
    }

    @Test
    public void poinnoZwrocicFizz() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String wynik = fizzBuzz.gra(3);
        Assertions.assertEquals("Fizz", wynik);
    }
}
