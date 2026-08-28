class Vehicle{
    int wheel=4;
    void moveforward(){
        System.out.print("move forward");
    }
    int seat=5;
}

class Toyota extends Vehicle{
    String color="white";
    String top="yes";
}

class Suv extends Toyota{
    String seatcol="sandal";
}
class Mahindra extends Toyota{
    String toy="meow kutty";
}

public class Hybrid_inherit {
    public static void main(String[]args){
        Suv car1=new Suv();
        Mahindra car2=new Mahindra();

        System.out.println(car1.color);
        System.out.println(car2.wheel);
        System.out.println(car2.top);
        System.out.println(car2.toy);

    }
}
