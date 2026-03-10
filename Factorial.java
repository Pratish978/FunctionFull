import java.util.Scanner;

public class Factorial {
    
    public static int factorial(int n){
        int f=1;

        for(int i=1; i<=n; i++){
            f=f*i;
        }
        return f;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to calculate its factorial: ");
        int n=sc.nextInt();
        int result = factorial(n);
        System.out.println("The factorial of " + n + " is: " + result);
    }
}
