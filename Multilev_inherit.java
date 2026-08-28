//multilevel inheritance:

class vehicle{
    int wheel=4;
    void moveforward(){
        System.out.print("move forward");
    }
}

class kia extends vehicle{
    int seat=5;
    int milage=20;
    int wheel=5;
}

class toyota extends kia{
    String color="black";
    String type="suv";
    
}



public class Multilev_inherit {
    public static void main(String[] args){
        kia car1=new kia();
        toyota car2=new toyota();

        System.out.println(car1.wheel);
        System.out.println(car2.seat);
        System.out.println(car2.wheel);
        System.out.println(car2.milage);
        System.out.println(car2.color);
        System.out.println(car2.wheel);

    }
}
