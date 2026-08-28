class A extends Thread{
     public void run(){
        for(int i=0;i<5;i++){
            System.out.println("hello world");
        }
     }
}

class B extends Thread{
     public void run(){
        for(int i=0;i<5;i++){
            System.out.println("IT");
        }
     }
}


public class Thread_ex {
    public static void main(String[] args){
        A a1=new A();
        B b1=new B();

        a1.start();
        b1.start();

        try{
            Thread.sleep(3000);
        }catch(Exception e){
             System.out.println(e);
        }
    }
}
