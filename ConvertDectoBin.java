//Convert a Number From Decimal To Binary

public class ConvertDectoBin{
    public static void decTobin(int n){
        int myNum = n;
        int pow = 0;
        int binNum =0;

        while(n > 0){
            int rem = n % 2; // reminder
            binNum = binNum + (rem*(int)Math.pow(10, pow));

            pow++;
            n=n/2; // quotient
        }
      
        System.out.println("Binary Form of " + myNum +  " = " + binNum);
    }
    public static void main(String args[]){
    decTobin(5);
    }
}