public class Exception_hand {
    public static void main(String[] args){
        int a=20;
        int b=4;
        try{
            int c= a/b;
            System.out.println(c);
        }catch(ArithmeticException e){
            System.out.println("b should not be 0");
        }catch(Exception e){
            System.out.println("some other error is oocured");
        }finally{
            System.out.println("thank you !");
        }

        System.out.print("Hello");
    }
}
