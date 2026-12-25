//Calculate Binomial Coefficient

public class FunctionBinomialCoefficient{

    public static int binomialcoeficient(int n,int r){

        int fact_n = calculatefactorial(n);
        int fact_r = calculatefactorial(r);
        int fact_nmr = calculatefactorial(n-r);
        
        int bincoeff = fact_n / (fact_r * fact_nmr);
        return bincoeff;

    }
        public static int calculatefactorial(int n){
        int f = 1;

        for(int i=1 ; i<=n; i++){
            f=f * i;
        }
        return f;

    }
    public static void main(String args[]){
        System.out.println(binomialcoeficient(5, 2));
    }
}