import java.util.Random;

public class Computer {
    public static int roll() {
        Random random = new Random();
        return random.nextInt(6) + 1;
    }

    public static void main(String[] args) {
        System.out.println("Computer got a " + roll());
    }
}