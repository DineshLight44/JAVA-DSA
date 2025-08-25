import java.util.Scanner;
public class QUES1 {

    // Function to calculate average of 3 numbers
    public static int num(int a, int b, int c) {
        int avg = (a + b + c) / 3;
        return avg;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking 3 inputs from the user
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        // Call the num() function and store the result
        int result = num(a, b, c);

        // Print the average
        System.out.println("Average is: " + result);
    }
}
