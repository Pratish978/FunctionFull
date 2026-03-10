 //Function Overloading:- It is a feature in Java that allows a class to have more than one method with the same name, but different parameters. Example

public class FunctionOverloading {
    
    public static int sum(int a, int b) {//Type of parameter is different. Number of parameter is same. Name of parameter is same.
        return a + b;
    }
    
    public static double sum(double a, double b) {//Type of parameter is different. Number of parameter is same. Name of parameter is same.
        return a + b;
    }
    
    public static void main(String[] args) {
        int result1 = sum(5, 10);
        double result2 = sum(5.5, 10.5);
        
        System.out.println("The sum of integers is: " + result1);
        System.out.println("The sum of doubles is: " + result2);
    }
} 
    

