import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest {
    @Test
    public void poinnoZwrocic1() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        int wynik = fizzBuzz.gra(1);
        Assertions.assertEquals(1, wynik);
    }
}
