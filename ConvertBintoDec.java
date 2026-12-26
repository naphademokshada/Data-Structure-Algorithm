// Convert Number binary to decimal

public class ConvertBintoDec{
    public static void binTodec(int binNum){
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;

        while(binNum > 0){
            int lastdigit = binNum % 10;               //base //Power
            decNum = decNum + (lastdigit * (int)Math.pow(2, pow));

            pow++;
            binNum = binNum/10;
        }
        System.out.println("Decimal of" + myNum + " = " + decNum);
    }
    public static void main(String args[]){
    binTodec(101);
    }
}