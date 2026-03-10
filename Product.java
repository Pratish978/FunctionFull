import java.util.*;

public class Product {

    public static int Product1(int a,int b){
        return a*b;
    }
    public static void main(String[] args) {
        Scanner Sc= new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a=Sc.nextInt();
        System.out.print("Enter second number: ");
        int b=Sc.nextInt();
        int result = Product1(a, b);
        System.out.println("The Product is: " + result);
    }
}
