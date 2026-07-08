import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number, originalNumber, remainder;
        int result = 0;

        System.out.print("Enter a number: ");
        number = sc.nextInt();

        originalNumber = number;

        while (number != 0) {
            remainder = number % 10;
            result = result + (remainder * remainder * remainder);
            number = number / 10;
        }

        if (result == originalNumber) {
            System.out.println(originalNumber + " is an Armstrong Number.");
        } else {
            System.out.println(originalNumber + " is not an Armstrong Number.");
        }

        sc.close();
    }
}
