public class OOPS{
    public static void main(String[] args) {
        Pen p1 = new Pen(); // create a pen object called P1
        p1.setColor("Blue");
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);
        p1.color = "Yellow";
        System.out.println(p1.color);
       

        Pencil pl1 = new Pencil(); // create a pencil object called P1
        pl1.setColor("Blue");
        System.out.println(pl1.getColor());
        pl1.setTip(5);
        System.out.println(pl1.getTip());
        pl1.setColor("Yellow");
        System.out.println(pl1.getColor());
       
       //Access Modifiers
        BankAccount myAcc = new BankAccount();
        myAcc.username = "mokshadanpahde";
        myAcc.setPassword("anbfhhff0");
    }
}
//Access modiefer
class BankAccount{
    public String username;
    private String password;
    public void setPassword(String pwd){
        password = pwd;
    }
}

//classes And Objects
class Pen {
    String color;
    int tip;

    void setColor(String newColor){
        color = newColor;
    }

    void setTip(int newTip){
        tip = newTip;
    }
}

//Classes and Objects
class Student{
    String name;
    int age;
    float percentage;//cgpa

    void calculate(int phy, int math, int chem){
        percentage = (phy+chem+math);
    }
}


// Getter And Setter
class Pencil {
    private String color;
    private int tip;

    String getColor(){
        return this.color;
    }
    int getTip(){
        return this.tip;
    }

    void setColor(String newColor){
        this.color = newColor;
    }

    void setTip(int tip){
       this.tip = tip;
    }
}