public class PrimeInRange {

        public static boolean isPrime(int num){
        if(num==2){
            return true;
        } 

        for(int i=2; i<=Math.sqrt(num); i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
    
    public static void Prime(int n){
        for(int i=2; i<=n; i++){
            if(isPrime(i)){
                System.out.println(i+" is a prime number.");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int n = 100;
        Prime(n);
    }
}
