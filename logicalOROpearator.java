public class logicalOROpearator{
    public static void main(String[] args){
        System.out.println( (3>2) || (5>3) ); // true
        System.out.println( (3>2) || (5<3) ); // true
        System.out.println( (3<2) || (5>3) ); // true
        System.out.println( (3<2) || (5<3) ); // false
    }
}