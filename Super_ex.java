class Vehicle{
    int wheels=4;
}
class Car extends Vehicle{
    int wheels=2;
    void display(){
        System.out.println(super.wheels);
    }
}
public class Super_ex {
    public static void main(String[]args){
    Car c1=new Car();
    c1.display();
    }
}
