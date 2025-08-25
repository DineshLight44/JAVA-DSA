import java.util.Scanner;

////            Write a function to print the sum of all odd numbers from 1 to n.


public class QUES2 {
    public static int n(int num){
        int sum = 0;
        for (int i = 0 ; i<=num;i++){
            if(i%2 != 0){
                sum +=i;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int numinp = sc.nextInt();

        int result = n(numinp);
        System.out.print("Sum of all odd numbers from 1 to " + numinp + " is: " + result);
    }
    }


