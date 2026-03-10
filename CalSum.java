import java.util.*;

public class CalSum{
    public static int sum(int a, int b) { //Int needs to return integer value. Paramter or Formal Parameters
        return a + b;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        
        int result = sum(a, b);//Argument or Actual Parameters
        System.out.println("The sum is: " + result);
    }
}