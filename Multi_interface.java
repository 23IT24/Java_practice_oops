interface vehicle{
    void moveforward();
}
interface vehicle2{
    void movebackward();
}
class Toyota implements vehicle,vehicle2{
    public void moveforward(){
        System.out.println("moving forward");
    }
    public void movebackward(){
        System.out.println("moving backward");
    }
}

public class Multi_interface {
    public static void main(String[] args){
        Toyota c1=new Toyota();
        
    }
}
