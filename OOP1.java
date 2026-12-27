//Constructor
public class OOP1{

    public static void main(String args[]){
        Student s1 = new Student("Mokshada");
        System.out.println(s1.name);
    }
}

class Student {
    String name;
    int roll;

    Student(String name){
       // System.out.println("Constructor is Called...");
        this.name = name;
}
}