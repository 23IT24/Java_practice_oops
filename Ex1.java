public class Ex1{
    public static void main(String[] args){
          
        Application a1=new Application();
        Application a2=new Application();

        a1.rollno=123456;
        a1.mark=541;
        a2.rollno=56789;
        a2.mark=560;

        System.out.print(a1.mark);
    }
}

class Application{
    int rollno=0;
    int mark=0;
    int cutoff=0;

    void play(){
        System.out.print("district player");
    }
}