interface Vehicle {
    void moveforward();
}

class Toyota implements Vehicle {
    public void moveforward() {
        System.out.println("moving forward with 120 speed");
    }
}

public class Interface {
    public static void main(String[] args) {
        Toyota v1 = new Toyota();
        v1.moveforward();
    }
}
 