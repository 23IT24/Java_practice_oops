// Abstract class example:

abstract class vehicle{
    void moveforward(){
        System.out.println("moving forward");
    }
}

class toyota extends vehicle{
      int wheel=4;
}

//absract method example:
abstract class vehicle2{
    abstract void movebackward();  // we can't able to define an abstract method so we only declare
}

class kia extends vehicle2{
    void movebackward(){
        System.out.println("moving backward");    // we able to define an object in this class after inherit from parent  
    }
}



public class Abstraction{
    public static void main(String[] args){
       // vehicle v2=new vehicle();   // it shows an error because we cant able to create an object for an abstract class
        toyota v1=new toyota();   // so we create another class and create an object for that
        v1.moveforward();   
        
        kia v3=new kia();
        v3.movebackward();
    }

}