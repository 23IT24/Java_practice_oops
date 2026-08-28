class vehicle{
    int wheel=4;
    void moveforward(){
        System.out.print("move forward");
    }
    int seat=5;
}

class kia extends vehicle{
    int milage=20;
}

class toyota extends vehicle{
    String color="white";
    String top="yes";

}

public class Hierarchy_inhert {
    public static void main(String[] args){
        kia car1=new kia();
        toyota car2=new toyota();

        System.out.println(car2.wheel);
        System.out.println(car2.seat);
        System.out.println(car1.seat);
        
    }
}
