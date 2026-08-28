class parent{
    void phone(){
        System.out.println("for phone calls");
    }
}

class child extends parent{
    void phone(){
        System.out.println("for play games");
    }
}

public class Polymorphism {
    public static void main(String[]args){
        parent p1=new parent();
        child c1=new child();
        p1.phone();
        c1.phone();
    }
}
