// types of constructor


public class OOP2{

    public static void main(String args[]){
        
    Student s1 = new Student();
    Student s2 = new Student("Mokshada");
    Student s3 = new Student(05);
    //Student s4 = new Student("aman", 567);
    }
}

class Student {
    String name;
    int roll;


    Student(){
        System.out.println("Constructor is called....");
    }

    Student(String name){
       // System.out.println("Constructor is Called...");
        this.name = name;
}
Student(int roll){
    this.roll = roll;
}
}