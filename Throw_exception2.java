import java.util.Scanner;
class Voting{
    static void vote(int age){
        if(age<18){
            throw new ArithmeticException("not eligible for voting");
        }else{
            throw new ArithmeticException("Eligible");
        }
    }
}
public class Throw_exception2 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        try{
            Voting.vote(age);
        }catch(ArithmeticException e){
            System.out.println(e);
        }
    }
}
