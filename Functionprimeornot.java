//Check a number is prime or not

public class Functionprimeornot{

    public static boolean isPrime(int n){
        boolean isPrime = true;
        for(int i = 2; i<=n; i++){
            if(n % i == 0){//completely divisng
                isPrime = false;
                //return false
                //return isPrime;
                break;
            }
        }
        return isPrime;
    }

// Also Used Built in function
    /*public static boolean isPrime(int n){
    if(n == 2){
        return true;
    }
    for(int i=2; i<=Math.sqrt(n);i++){
        if(n % i == 0){
            return false;
        }
    }
    return true;
}*/
    
    public static void main(String args[]){
       System.out.println(isPrime(12));
    }
}