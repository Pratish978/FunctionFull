public class Binomial {
    
        public static int factorial(int n){
        int f=1;

        for(int i=1; i<=n; i++){
            f=f*i;
        }
        return f;
        }

    public static int binomialCoefficient(int n, int r) {
        return factorial(n) / (factorial(r) * factorial(n - r));
    }
    
    public static void main(String[] args) {
        int n = 5;
        int r = 2;
        int result = binomialCoefficient(n, r);
        System.out.println("The binomial coefficient of " + n + " and " + r + " is: " + result);
    }
}


//Inbuild vs User Defined Function:-
//Inbuild Function:- It is already defined in the programming language and can be used directly. Example: System.out.println(), Math.sqrt(), etc.
//User Defined Function:- It is defined by the user to perform a specific task. Example: factorial(), binomialCoefficient().

