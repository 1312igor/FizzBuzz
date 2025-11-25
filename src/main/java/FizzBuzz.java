public class FizzBuzz {

    public String gra(int liczba) {
        if (liczba % 3 == 0) {
            return "Fizz";
        } else {
            return String.valueOf(liczba);
        }
    }
}
