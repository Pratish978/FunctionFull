public class Swap {

    public static void swap(int a, int b) {
        int temp = a; // Store the value of a in a temporary variable
        a = b; // Assign the value of b to a
        b = temp; // Assign the value of temp (original a) to b
        System.out.println(" a = " + a + ", b = " + b);//Call by Value : When we pass the value of a variable to a function, it is called call by value. In this case, the function receives a copy of the variable's value, and any changes made to the variable inside the function do not affect the original variable outside the function.
    }
    public static void main(String[] args) {
        int a=5;
        int b=10;
        swap(a, b); // Call the swap function with a and b as arguments
        System.out.println(" a = " + a + ", b = " + b);//Call by Reference : When we pass the reference of a variable to a function, it is called call by reference. In this case, the function receives a reference to the original variable, and any changes made to the variable inside the function will affect the original variable outside the function.
    }
}
