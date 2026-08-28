//Sigle level inheritance:

public class Inheritance {
    public static void main(String [] args){
         kia car1=new kia();
         System.out.println(car1.wheel);
    }
}

class vehicle{
    int wheel=4;
    void moveforward(){
        System.out.print("move forward");
    }
}

class kia extends vehicle{
    int seat=5;
    int milage=20;
}

