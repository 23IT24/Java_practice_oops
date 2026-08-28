class ex1{
    void div()throws Exception{
          int a=10;
          int b=0;
          int c=a/b;
          System.out.println(c);
    }

    }


public class Throws_exception {
    public static void main(String[] args){
        ex1 math=new ex1();
        try{
            math.div();
        }catch(Exception e){
            System.out.print(e);
        }
    }
}
