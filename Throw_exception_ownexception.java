class ex2{
    void div() throws Myexception{
        int a=10;
        int b=20;
        if(a<b){
            throw new Myexception();
        }
        int c=a/b;
        System.out.println(c);
    }
}

class Myexception extends Exception{
    Myexception(){
        super("denominator must less than numerator");
    }
}

public class Throw_exception_ownexception {
    public static void main(String[] args){
        ex2 a1=new ex2();
        try{
        a1.div();
        }catch(Exception e){
            System.out.print(e);
        }
    }
}
