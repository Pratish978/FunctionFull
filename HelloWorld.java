//Print Hello World 3 Times using Function:-

public class HelloWorld {

    public static void printHello() { //Void does not need to return any value . Int needs to return integer value.
        System.out.println("Hello, World!");
        System.out.println("Hello, World!");
        System.out.println("Hello, World!");
    }
    
    public static void main(String[] args) {
       for(int i = 1; i <= 3; i++) {
        printHello();
      }
    }
}