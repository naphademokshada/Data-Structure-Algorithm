//Calculate Factorial Of n number

public class Functionfactorial{

    public static int calculatefactorial(int n){
        int f = 1;

        for(int i=1 ; i<=n; i++){
            f=f * i;
        }
        return f;

    }
    public static void main(String args[]){
        System.out.println( calculatefactorial(7));
    }
}